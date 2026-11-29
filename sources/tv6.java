// default package

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tv6 implements vk {
    public i74 F;
    public kq G;
    public kq H;
    public kq I;
    public np4 J;
    public np4 K;
    public np4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final vd3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = re0.a();
    public final bvb f = new bvb();
    public final zub h = new zub();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public tv6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        vd3 vd3Var = new vd3();
        this.c = vd3Var;
        vd3Var.d = this;
    }

    public static tv6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new tv6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(kq kqVar) {
        String str;
        if (kqVar == null) {
            return false;
        }
        String str2 = (String) kqVar.d;
        vd3 vd3Var = this.c;
        synchronized (vd3Var) {
            str = vd3Var.f;
        }
        return str2.equals(str);
    }

    public final void c() {
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.S) {
            builder.setAudioUnderrunCount(this.R);
            this.w.setVideoFramesDropped(this.P);
            this.w.setVideoFramesPlayed(this.Q);
            Long l = (Long) this.n.get(this.s);
            this.w.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.r.get(this.s);
            this.w.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.w.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() { // from class: rv6
                @Override // java.lang.Runnable
                public final void run() {
                    tv6.this.e(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.R = 0;
        this.P = 0;
        this.Q = 0;
        this.J = null;
        this.K = null;
        this.L = null;
        this.S = false;
    }

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void g(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void h(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // vk
    public final void i(hv6 hv6Var) {
        this.N = hv6Var.a;
    }

    @Override // vk
    public final void j(xa3 xa3Var) {
        this.P += xa3Var.g;
        this.Q += xa3Var.e;
    }

    @Override // vk
    public final void k(uk ukVar, int i, long j) {
        s17 s17Var = ukVar.d;
        if (s17Var != null) {
            String d = this.c.d(ukVar.b, s17Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(cvb cvbVar, s17 s17Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (s17Var == null || (b = cvbVar.b(s17Var.a)) == -1) {
            return;
        }
        zub zubVar = this.h;
        int i = 0;
        cvbVar.f(b, zubVar, false);
        int i2 = zubVar.c;
        bvb bvbVar = this.f;
        cvbVar.n(i2, bvbVar);
        yu6 yu6Var = bvbVar.b.b;
        if (yu6Var != null) {
            int M = ifc.M(yu6Var.a, yu6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (bvbVar.l != -9223372036854775807L && !bvbVar.j && !bvbVar.h && !bvbVar.a()) {
            builder.setMediaDurationMillis(ifc.i0(bvbVar.l));
        }
        builder.setPlaybackType(bvbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // vk
    public final void n(ijc ijcVar) {
        kq kqVar = this.G;
        if (kqVar != null) {
            np4 np4Var = (np4) kqVar.c;
            if (np4Var.B == -1) {
                mp4 a = np4Var.a();
                a.z = ijcVar.a;
                a.A = ijcVar.b;
                this.G = new kq(new np4(a), kqVar.b, (String) kqVar.d);
            }
        }
    }

    public final void o(uk ukVar, String str) {
        s17 s17Var = ukVar.d;
        if (s17Var == null || !s17Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(ukVar.b, s17Var);
        }
    }

    public final void p(uk ukVar, String str) {
        s17 s17Var = ukVar.d;
        if ((s17Var == null || !s17Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, np4 np4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (np4Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = np4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = np4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = np4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = np4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = np4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = np4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = np4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = np4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = np4Var.d;
            if (str4 != null) {
                String str5 = ifc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = np4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: ov6
            @Override // java.lang.Runnable
            public final void run() {
                tv6.this.l(build);
            }
        });
    }

    @Override // vk
    public final void s(i74 i74Var) {
        this.F = i74Var;
    }

    @Override // vk
    public final void u(uk ukVar, hv6 hv6Var) {
        s17 s17Var = ukVar.d;
        if (s17Var != null) {
            np4 np4Var = hv6Var.c;
            np4Var.getClass();
            int i = hv6Var.d;
            cvb cvbVar = ukVar.b;
            s17Var.getClass();
            kq kqVar = new kq(np4Var, i, this.c.d(cvbVar, s17Var));
            int i2 = hv6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = kqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = kqVar;
                    return;
                }
            }
            this.G = kqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vk
    public final void w(uk ukVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0506  */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [kq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // vk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(v74 v74Var, si2 si2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        b39 b39Var;
        b39 b39Var2;
        byte b7;
        byte b8;
        byte b9;
        byte b10;
        byte b11;
        int i2;
        int i3;
        byte b12;
        ?? r9;
        byte b13;
        byte b14;
        np4 np4Var;
        ps3 ps3Var;
        int i4;
        if (((pl4) si2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((pl4) si2Var.b).a.size(); i5++) {
            int a = ((pl4) si2Var.b).a(i5);
            uk ukVar = (uk) ((SparseArray) si2Var.c).get(a);
            ukVar.getClass();
            vd3 vd3Var = this.c;
            if (a == 0) {
                synchronized (vd3Var) {
                    vd3Var.d.getClass();
                    cvb cvbVar = vd3Var.e;
                    vd3Var.e = ukVar.b;
                    Iterator it = vd3Var.c.values().iterator();
                    while (it.hasNext()) {
                        ud3 ud3Var = (ud3) it.next();
                        if (!ud3Var.b(cvbVar, vd3Var.e) || ud3Var.a(ukVar)) {
                            it.remove();
                            if (ud3Var.a.equals(vd3Var.f)) {
                                vd3Var.a(ud3Var);
                            }
                            if (ud3Var.e) {
                                vd3Var.d.p(ukVar, ud3Var.a);
                            }
                        }
                    }
                    vd3Var.e(ukVar);
                }
            } else if (a == 11) {
                vd3Var.g(ukVar, this.x);
            } else {
                vd3Var.f(ukVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (si2Var.y(0)) {
            uk ukVar2 = (uk) ((SparseArray) si2Var.c).get(0);
            ukVar2.getClass();
            if (this.w != null) {
                m(ukVar2.b, ukVar2.d);
            }
        }
        if (si2Var.y(2) && this.w != null) {
            iq5 listIterator = v74Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    ps3Var = null;
                    break;
                }
                f5c f5cVar = (f5c) listIterator.next();
                for (int i6 = 0; i6 < f5cVar.a; i6++) {
                    if (f5cVar.e[i6] && (ps3Var = f5cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (ps3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = ifc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= ps3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = ps3Var.a[i7].b;
                    if (uuid.equals(o61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(o61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(o61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (si2Var.y(1011)) {
            this.R++;
        }
        i74 i74Var = this.F;
        if (i74Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = i74Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                b39Var = new b39(20, 0, (byte) 1);
            } else {
                if (i74Var instanceof i74) {
                    z = i74Var.d == 1;
                    i = i74Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = i74Var.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    int i9 = 28;
                    b = 8;
                    b2 = 4;
                    b3 = 7;
                    b4 = 6;
                    b5 = 9;
                    if (z) {
                        if (i == 0 || i == 1) {
                            b39Var = new b39(35, 0, (byte) 1);
                        } else if (i == 3) {
                            b39Var = new b39(15, 0, (byte) 1);
                        } else if (i == 2) {
                            b39Var = new b39(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                        this.b.execute(new Runnable() { // from class: qv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tv6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof no6) {
                        b6 = 13;
                        b39Var2 = new b39(13, ifc.B(((no6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof ko6) {
                            b39Var = new b39(14, ((ko6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            b39Var = new b39(14, 0, (byte) 1);
                        } else if (cause instanceof t40) {
                            b39Var = new b39(17, 0, (byte) 1);
                        } else if (cause instanceof w40) {
                            b39Var2 = new b39(18, ((w40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (ifc.A(errorCode)) {
                                case 6002:
                                    i9 = 24;
                                    break;
                                case 6003:
                                    break;
                                case 6004:
                                    i9 = 25;
                                    break;
                                case 6005:
                                    i9 = 26;
                                    break;
                                default:
                                    i9 = 27;
                                    break;
                            }
                            b39Var2 = new b39(i9, errorCode, (byte) 1);
                        } else {
                            b39Var = new b39(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                        this.b.execute(new Runnable() { // from class: qv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tv6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    b39Var = b39Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                    this.b.execute(new Runnable() { // from class: qv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tv6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof hk5) {
                    b39Var = new b39(5, ((hk5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof gk5) || (cause instanceof q08)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        b39Var = new b39(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof fk5;
                        if (z3 || (cause instanceof mbc)) {
                            b7 = 9;
                            if (ex2.g(context).h() == 1) {
                                b39Var = new b39(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    b39Var = new b39(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        b39Var = new b39(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((fk5) cause).b == 1) {
                                            b39Var = new b39(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            b39Var = new b39(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                                this.b.execute(new Runnable() { // from class: qv6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        tv6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            b39Var = new b39(21, 0, (byte) 1);
                        } else if (cause instanceof qs3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = ifc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (ifc.A(B)) {
                                    case 6002:
                                        i2 = 24;
                                        break;
                                    case 6003:
                                        i2 = 28;
                                        break;
                                    case 6004:
                                        i2 = 25;
                                        break;
                                    case 6005:
                                        i2 = 26;
                                        break;
                                    default:
                                        i2 = 27;
                                        break;
                                }
                                b39Var = new b39(i2, B, (byte) 1);
                            } else {
                                b39Var = cause3 instanceof MediaDrmResetException ? new b39(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new b39(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new b39(29, 0, (byte) 1) : cause3 instanceof idc ? new b39(23, 0, (byte) 1) : cause3 instanceof cc3 ? new b39(28, 0, (byte) 1) : new b39(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof yb4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            b39Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new b39(32, 0, (byte) 1) : new b39(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            b39Var = new b39(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                        this.b.execute(new Runnable() { // from class: qv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tv6.this.g(build2222);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    b5 = b7;
                    b3 = b8;
                    b4 = b9;
                    b2 = b10;
                    b = b11;
                    b6 = 13;
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
                    this.b.execute(new Runnable() { // from class: qv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tv6.this.g(build22222);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                }
            }
            b6 = 13;
            b = 8;
            b2 = 4;
            b3 = 7;
            b4 = 6;
            b5 = 9;
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b39Var.b).setSubErrorCode(b39Var.c).setException(i74Var).build();
            this.b.execute(new Runnable() { // from class: qv6
                @Override // java.lang.Runnable
                public final void run() {
                    tv6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (si2Var.y(i3)) {
            g5c f0 = v74Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    np4Var = null;
                } else {
                    np4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, np4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = np4Var;
                    q(0, elapsedRealtime, np4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, np4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = np4Var;
                    q(2, elapsedRealtime, np4Var, i12);
                }
                r9 = np4Var;
                if (a(this.G)) {
                    kq kqVar = this.G;
                    np4 np4Var2 = (np4) kqVar.c;
                    if (np4Var2.B != -1) {
                        int i13 = kqVar.b;
                        if (!Objects.equals(this.J, np4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = np4Var2;
                            q(1, elapsedRealtime, np4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    kq kqVar2 = this.H;
                    np4 np4Var3 = (np4) kqVar2.c;
                    int i15 = kqVar2.b;
                    if (!Objects.equals(this.K, np4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = np4Var3;
                        q(0, elapsedRealtime, np4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    kq kqVar3 = this.I;
                    np4 np4Var4 = (np4) kqVar3.c;
                    int i17 = kqVar3.b;
                    if (!Objects.equals(this.L, np4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = np4Var4;
                        q(2, elapsedRealtime, np4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (ex2.g(this.a).h()) {
                    case 0:
                        b13 = 0;
                        break;
                    case 1:
                        b13 = b5;
                        break;
                    case 2:
                        b13 = 2;
                        break;
                    case 3:
                        b13 = b12;
                        break;
                    case 4:
                        b13 = 5;
                        break;
                    case 5:
                        b13 = b4;
                        break;
                    case 6:
                    case 8:
                    default:
                        b13 = 1;
                        break;
                    case 7:
                        b13 = 3;
                        break;
                    case 9:
                        b13 = b;
                        break;
                    case 10:
                        b13 = b3;
                        break;
                }
                if (b13 != this.E) {
                    this.E = b13;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b13).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: pv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tv6.this.f(build3);
                        }
                    });
                }
                if (v74Var.h() != 2) {
                    this.M = false;
                }
                if (v74Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (si2Var.y(10)) {
                        this.O = true;
                    }
                }
                int h = v74Var.h();
                if (!this.M) {
                    b6 = 5;
                } else if (!this.O) {
                    if (h == b12) {
                        b6 = 11;
                    } else {
                        b6 = 12;
                        if (h == 2) {
                            byte b15 = this.y;
                            if (b15 == 0 || b15 == 2 || b15 == 12) {
                                b6 = 2;
                            } else if (v74Var.s()) {
                                if (v74Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (v74Var.s()) {
                                    if (v74Var.v0() != 0) {
                                        b6 = b5;
                                    }
                                    b6 = b14;
                                } else {
                                    b6 = b12;
                                }
                            } else if (h != 1 || this.y == 0) {
                                b6 = this.y;
                            }
                        }
                    }
                }
                if (this.y != b6) {
                    this.y = b6;
                    this.S = true;
                    final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.y).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: sv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tv6.this.h(build4);
                        }
                    });
                }
                if (si2Var.y(1028)) {
                    return;
                }
                vd3 vd3Var2 = this.c;
                uk ukVar3 = (uk) ((SparseArray) si2Var.c).get(1028);
                ukVar3.getClass();
                vd3Var2.b(ukVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (a(this.G)) {
        }
        if (a(this.H)) {
        }
        if (a(this.I)) {
        }
        switch (ex2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (v74Var.h() != 2) {
        }
        if (v74Var.U() != null) {
        }
        int h2 = v74Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (si2Var.y(1028)) {
        }
    }

    @Override // vk
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override // vk
    public final void onSeekStarted(uk ukVar) {
    }
}
