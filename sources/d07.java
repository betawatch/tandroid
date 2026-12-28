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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d07 implements bl {
    public n94 I;
    public wq J;
    public wq K;
    public wq L;
    public dt4 M;
    public dt4 N;
    public dt4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final gf3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pf0.a();
    public final bne f = new bne();
    public final zme h = new zme();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public d07(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        gf3 gf3Var = new gf3();
        this.c = gf3Var;
        gf3Var.d = this;
    }

    public static d07 e(Context context) {
        MediaMetricsManager g = ji6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new d07(context, g.createPlaybackSession());
    }

    @Override // bl
    public final void a(rz6 rz6Var) {
        this.Q = rz6Var.a;
    }

    @Override // bl
    public final void b(tb3 tb3Var) {
        this.S += tb3Var.g;
        this.T += tb3Var.e;
    }

    public final boolean c(wq wqVar) {
        String str;
        if (wqVar == null) {
            return false;
        }
        String str2 = (String) wqVar.d;
        gf3 gf3Var = this.c;
        synchronized (gf3Var) {
            str = gf3Var.f;
        }
        return str2.equals(str);
    }

    @Override // bl
    public final void d(al alVar, int i, long j) {
        a67 a67Var = alVar.d;
        if (a67Var != null) {
            String d = this.c.d(alVar.b, a67Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void f() {
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.V) {
            builder.setAudioUnderrunCount(this.U);
            this.w.setVideoFramesDropped(this.S);
            this.w.setVideoFramesPlayed(this.T);
            Long l = (Long) this.n.get(this.s);
            this.w.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.r.get(this.s);
            this.w.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.w.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() { // from class: b07
                @Override // java.lang.Runnable
                public final void run() {
                    d07.this.h(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.U = 0;
        this.S = 0;
        this.T = 0;
        this.M = null;
        this.N = null;
        this.O = null;
        this.V = false;
    }

    public final LogSessionId g() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void h(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void i(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void j(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void k(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(cne cneVar, a67 a67Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (a67Var == null || (b = cneVar.b(a67Var.a)) == -1) {
            return;
        }
        zme zmeVar = this.h;
        int i = 0;
        cneVar.f(b, zmeVar, false);
        int i2 = zmeVar.c;
        bne bneVar = this.f;
        cneVar.n(i2, bneVar);
        iz6 iz6Var = bneVar.b.b;
        if (iz6Var != null) {
            int O = t7f.O(iz6Var.a, iz6Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (bneVar.l != -9223372036854775807L && !bneVar.j && !bneVar.h && !bneVar.a()) {
            builder.setMediaDurationMillis(t7f.n0(bneVar.l));
        }
        builder.setPlaybackType(bneVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // bl
    public final void n(edf edfVar) {
        wq wqVar = this.J;
        if (wqVar != null) {
            dt4 dt4Var = (dt4) wqVar.c;
            if (dt4Var.B == -1) {
                ct4 a = dt4Var.a();
                a.z = edfVar.a;
                a.A = edfVar.b;
                this.J = new wq(new dt4(a), wqVar.b, (String) wqVar.d);
            }
        }
    }

    public final void o(al alVar, String str) {
        a67 a67Var = alVar.d;
        if (a67Var == null || !a67Var.c()) {
            f();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(alVar.b, a67Var);
        }
    }

    public final void p(al alVar, String str) {
        a67 a67Var = alVar.d;
        if ((a67Var == null || !a67Var.c()) && str.equals(this.s)) {
            f();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, dt4 dt4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (dt4Var != null) {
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
            String str = dt4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = dt4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = dt4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = dt4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = dt4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = dt4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = dt4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = dt4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = dt4Var.d;
            if (str4 != null) {
                String str5 = t7f.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = dt4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: yz6
            @Override // java.lang.Runnable
            public final void run() {
                d07.this.l(build);
            }
        });
    }

    @Override // bl
    public final void s(n94 n94Var) {
        this.I = n94Var;
    }

    @Override // bl
    public final void u(al alVar, rz6 rz6Var) {
        a67 a67Var = alVar.d;
        if (a67Var != null) {
            dt4 dt4Var = rz6Var.c;
            dt4Var.getClass();
            int i = rz6Var.d;
            cne cneVar = alVar.b;
            a67Var.getClass();
            wq wqVar = new wq(dt4Var, i, this.c.d(cneVar, a67Var));
            int i2 = rz6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.K = wqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.L = wqVar;
                    return;
                }
            }
            this.J = wqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bl
    public final void w(al alVar, int i) {
        if (i == 1) {
            this.P = true;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [wq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // bl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(ea4 ea4Var, fj2 fj2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        b99 b99Var;
        b99 b99Var2;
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
        dt4 dt4Var;
        wu3 wu3Var;
        int i4;
        if (((cp4) fj2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((cp4) fj2Var.b).a.size(); i5++) {
            int a = ((cp4) fj2Var.b).a(i5);
            al alVar = (al) ((SparseArray) fj2Var.c).get(a);
            alVar.getClass();
            gf3 gf3Var = this.c;
            if (a == 0) {
                synchronized (gf3Var) {
                    gf3Var.d.getClass();
                    cne cneVar = gf3Var.e;
                    gf3Var.e = alVar.b;
                    Iterator it = gf3Var.c.values().iterator();
                    while (it.hasNext()) {
                        ff3 ff3Var = (ff3) it.next();
                        if (!ff3Var.b(cneVar, gf3Var.e) || ff3Var.a(alVar)) {
                            it.remove();
                            if (ff3Var.a.equals(gf3Var.f)) {
                                gf3Var.a(ff3Var);
                            }
                            if (ff3Var.e) {
                                gf3Var.d.p(alVar, ff3Var.a);
                            }
                        }
                    }
                    gf3Var.e(alVar);
                }
            } else if (a == 11) {
                gf3Var.g(alVar, this.x);
            } else {
                gf3Var.f(alVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (fj2Var.y(0)) {
            al alVar2 = (al) ((SparseArray) fj2Var.c).get(0);
            alVar2.getClass();
            if (this.w != null) {
                m(alVar2.b, alVar2.d);
            }
        }
        if (fj2Var.y(2) && this.w != null) {
            xr4 listIterator = ea4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    wu3Var = null;
                    break;
                }
                hxe hxeVar = (hxe) listIterator.next();
                for (int i6 = 0; i6 < hxeVar.a; i6++) {
                    if (hxeVar.e[i6] && (wu3Var = hxeVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (wu3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = t7f.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= wu3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = wu3Var.a[i7].b;
                    if (uuid.equals(h71.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(h71.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(h71.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (fj2Var.y(1011)) {
            this.U++;
        }
        n94 n94Var = this.I;
        if (n94Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = n94Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                b99Var = new b99(20, 0, (byte) 1);
            } else {
                if (n94Var instanceof n94) {
                    z = n94Var.d == 1;
                    i = n94Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = n94Var.getCause();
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
                            b99Var = new b99(35, 0, (byte) 1);
                        } else if (i == 3) {
                            b99Var = new b99(15, 0, (byte) 1);
                        } else if (i == 2) {
                            b99Var = new b99(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                        this.b.execute(new Runnable() { // from class: a07
                            @Override // java.lang.Runnable
                            public final void run() {
                                d07.this.j(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof jt6) {
                        b6 = 13;
                        b99Var2 = new b99(13, t7f.D(((jt6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof ht6) {
                            b99Var = new b99(14, ((ht6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            b99Var = new b99(14, 0, (byte) 1);
                        } else if (cause instanceof w50) {
                            b99Var = new b99(17, 0, (byte) 1);
                        } else if (cause instanceof z50) {
                            b99Var2 = new b99(18, ((z50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (t7f.C(errorCode)) {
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
                            b99Var2 = new b99(i9, errorCode, (byte) 1);
                        } else {
                            b99Var = new b99(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                        this.b.execute(new Runnable() { // from class: a07
                            @Override // java.lang.Runnable
                            public final void run() {
                                d07.this.j(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    b99Var = b99Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                    this.b.execute(new Runnable() { // from class: a07
                        @Override // java.lang.Runnable
                        public final void run() {
                            d07.this.j(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof ap5) {
                    b99Var = new b99(5, ((ap5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof zo5) || (cause instanceof c78)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        b99Var = new b99(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof yo5;
                        if (z3 || (cause instanceof l3f)) {
                            b7 = 9;
                            if (ux2.g(context).h() == 1) {
                                b99Var = new b99(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    b99Var = new b99(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        b99Var = new b99(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((yo5) cause).b == 1) {
                                            b99Var = new b99(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            b99Var = new b99(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                                this.b.execute(new Runnable() { // from class: a07
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        d07.this.j(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            b99Var = new b99(21, 0, (byte) 1);
                        } else if (cause instanceof xu3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = t7f.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (t7f.C(D)) {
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
                                b99Var = new b99(i2, D, (byte) 1);
                            } else {
                                b99Var = cause3 instanceof MediaDrmResetException ? new b99(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new b99(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new b99(29, 0, (byte) 1) : cause3 instanceof m5f ? new b99(23, 0, (byte) 1) : cause3 instanceof dd3 ? new b99(28, 0, (byte) 1) : new b99(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof nf4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            b99Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new b99(32, 0, (byte) 1) : new b99(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            b99Var = new b99(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                        this.b.execute(new Runnable() { // from class: a07
                            @Override // java.lang.Runnable
                            public final void run() {
                                d07.this.j(build2222);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    b5 = b7;
                    b3 = b8;
                    b4 = b9;
                    b2 = b10;
                    b = b11;
                    b6 = 13;
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
                    this.b.execute(new Runnable() { // from class: a07
                        @Override // java.lang.Runnable
                        public final void run() {
                            d07.this.j(build22222);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                }
            }
            b6 = 13;
            b = 8;
            b2 = 4;
            b3 = 7;
            b4 = 6;
            b5 = 9;
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(b99Var.b).setSubErrorCode(b99Var.c).setException(n94Var).build();
            this.b.execute(new Runnable() { // from class: a07
                @Override // java.lang.Runnable
                public final void run() {
                    d07.this.j(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (fj2Var.y(i3)) {
            ixe f0 = ea4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    dt4Var = null;
                } else {
                    dt4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, dt4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = dt4Var;
                    q(0, elapsedRealtime, dt4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, dt4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = dt4Var;
                    q(2, elapsedRealtime, dt4Var, i12);
                }
                r9 = dt4Var;
                if (c(this.J)) {
                    wq wqVar = this.J;
                    dt4 dt4Var2 = (dt4) wqVar.c;
                    if (dt4Var2.B != -1) {
                        int i13 = wqVar.b;
                        if (!Objects.equals(this.M, dt4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = dt4Var2;
                            q(1, elapsedRealtime, dt4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (c(this.K)) {
                    wq wqVar2 = this.K;
                    dt4 dt4Var3 = (dt4) wqVar2.c;
                    int i15 = wqVar2.b;
                    if (!Objects.equals(this.N, dt4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = dt4Var3;
                        q(0, elapsedRealtime, dt4Var3, i16);
                    }
                    this.K = r9;
                }
                if (c(this.L)) {
                    wq wqVar3 = this.L;
                    dt4 dt4Var4 = (dt4) wqVar3.c;
                    int i17 = wqVar3.b;
                    if (!Objects.equals(this.O, dt4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = dt4Var4;
                        q(2, elapsedRealtime, dt4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (ux2.g(this.a).h()) {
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
                if (b13 != this.H) {
                    this.H = b13;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b13).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: zz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            d07.this.i(build3);
                        }
                    });
                }
                if (ea4Var.h() != 2) {
                    this.P = false;
                }
                if (ea4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (fj2Var.y(10)) {
                        this.R = true;
                    }
                }
                int h = ea4Var.h();
                if (!this.P) {
                    b6 = 5;
                } else if (!this.R) {
                    if (h == b12) {
                        b6 = 11;
                    } else {
                        b6 = 12;
                        if (h == 2) {
                            byte b15 = this.y;
                            if (b15 == 0 || b15 == 2 || b15 == 12) {
                                b6 = 2;
                            } else if (ea4Var.s()) {
                                if (ea4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (ea4Var.s()) {
                                    if (ea4Var.v0() != 0) {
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
                    this.V = true;
                    final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.y).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: c07
                        @Override // java.lang.Runnable
                        public final void run() {
                            d07.this.k(build4);
                        }
                    });
                }
                if (fj2Var.y(1028)) {
                    return;
                }
                gf3 gf3Var2 = this.c;
                al alVar3 = (al) ((SparseArray) fj2Var.c).get(1028);
                alVar3.getClass();
                gf3Var2.b(alVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (c(this.J)) {
        }
        if (c(this.K)) {
        }
        if (c(this.L)) {
        }
        switch (ux2.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (ea4Var.h() != 2) {
        }
        if (ea4Var.U() != null) {
        }
        int h2 = ea4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (fj2Var.y(1028)) {
        }
    }

    @Override // bl
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // bl
    public final void onSeekStarted(al alVar) {
    }
}
