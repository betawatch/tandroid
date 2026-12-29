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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k17 implements bl {
    public o94 I;
    public wq J;
    public wq K;
    public wq L;
    public et4 M;
    public et4 N;
    public et4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final hf3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pf0.a();
    public final cqe f = new cqe();
    public final aqe h = new aqe();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public k17(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        hf3 hf3Var = new hf3();
        this.c = hf3Var;
        hf3Var.d = this;
    }

    public static k17 e(Context context) {
        MediaMetricsManager g = ej6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new k17(context, g.createPlaybackSession());
    }

    @Override // bl
    public final void a(y07 y07Var) {
        this.Q = y07Var.a;
    }

    @Override // bl
    public final void b(ub3 ub3Var) {
        this.S += ub3Var.g;
        this.T += ub3Var.e;
    }

    public final boolean c(wq wqVar) {
        String str;
        if (wqVar == null) {
            return false;
        }
        String str2 = (String) wqVar.d;
        hf3 hf3Var = this.c;
        synchronized (hf3Var) {
            str = hf3Var.f;
        }
        return str2.equals(str);
    }

    @Override // bl
    public final void d(al alVar, int i, long j) {
        h77 h77Var = alVar.d;
        if (h77Var != null) {
            String d = this.c.d(alVar.b, h77Var);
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
            this.b.execute(new Runnable() { // from class: i17
                @Override // java.lang.Runnable
                public final void run() {
                    k17.this.h(build);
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

    public final void m(dqe dqeVar, h77 h77Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (h77Var == null || (b = dqeVar.b(h77Var.a)) == -1) {
            return;
        }
        aqe aqeVar = this.h;
        int i = 0;
        dqeVar.f(b, aqeVar, false);
        int i2 = aqeVar.c;
        cqe cqeVar = this.f;
        dqeVar.n(i2, cqeVar);
        p07 p07Var = cqeVar.b.b;
        if (p07Var != null) {
            int O = lbf.O(p07Var.a, p07Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (cqeVar.l != -9223372036854775807L && !cqeVar.j && !cqeVar.h && !cqeVar.a()) {
            builder.setMediaDurationMillis(lbf.n0(cqeVar.l));
        }
        builder.setPlaybackType(cqeVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // bl
    public final void n(ahf ahfVar) {
        wq wqVar = this.J;
        if (wqVar != null) {
            et4 et4Var = (et4) wqVar.c;
            if (et4Var.B == -1) {
                dt4 a = et4Var.a();
                a.z = ahfVar.a;
                a.A = ahfVar.b;
                this.J = new wq(new et4(a), wqVar.b, (String) wqVar.d);
            }
        }
    }

    public final void o(al alVar, String str) {
        h77 h77Var = alVar.d;
        if (h77Var == null || !h77Var.c()) {
            f();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(alVar.b, h77Var);
        }
    }

    public final void p(al alVar, String str) {
        h77 h77Var = alVar.d;
        if ((h77Var == null || !h77Var.c()) && str.equals(this.s)) {
            f();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, et4 et4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (et4Var != null) {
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
            String str = et4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = et4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = et4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = et4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = et4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = et4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = et4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = et4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = et4Var.d;
            if (str4 != null) {
                String str5 = lbf.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = et4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: f17
            @Override // java.lang.Runnable
            public final void run() {
                k17.this.l(build);
            }
        });
    }

    @Override // bl
    public final void s(o94 o94Var) {
        this.I = o94Var;
    }

    @Override // bl
    public final void u(al alVar, y07 y07Var) {
        h77 h77Var = alVar.d;
        if (h77Var != null) {
            et4 et4Var = y07Var.c;
            et4Var.getClass();
            int i = y07Var.d;
            dqe dqeVar = alVar.b;
            h77Var.getClass();
            wq wqVar = new wq(et4Var, i, this.c.d(dqeVar, h77Var));
            int i2 = y07Var.b;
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
    public final void x(fa4 fa4Var, gj2 gj2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        ua9 ua9Var;
        ua9 ua9Var2;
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
        et4 et4Var;
        xu3 xu3Var;
        int i4;
        if (((dp4) gj2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((dp4) gj2Var.b).a.size(); i5++) {
            int a = ((dp4) gj2Var.b).a(i5);
            al alVar = (al) ((SparseArray) gj2Var.c).get(a);
            alVar.getClass();
            hf3 hf3Var = this.c;
            if (a == 0) {
                synchronized (hf3Var) {
                    hf3Var.d.getClass();
                    dqe dqeVar = hf3Var.e;
                    hf3Var.e = alVar.b;
                    Iterator it = hf3Var.c.values().iterator();
                    while (it.hasNext()) {
                        gf3 gf3Var = (gf3) it.next();
                        if (!gf3Var.b(dqeVar, hf3Var.e) || gf3Var.a(alVar)) {
                            it.remove();
                            if (gf3Var.a.equals(hf3Var.f)) {
                                hf3Var.a(gf3Var);
                            }
                            if (gf3Var.e) {
                                hf3Var.d.p(alVar, gf3Var.a);
                            }
                        }
                    }
                    hf3Var.e(alVar);
                }
            } else if (a == 11) {
                hf3Var.g(alVar, this.x);
            } else {
                hf3Var.f(alVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (gj2Var.y(0)) {
            al alVar2 = (al) ((SparseArray) gj2Var.c).get(0);
            alVar2.getClass();
            if (this.w != null) {
                m(alVar2.b, alVar2.d);
            }
        }
        if (gj2Var.y(2) && this.w != null) {
            yr4 listIterator = fa4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    xu3Var = null;
                    break;
                }
                k0f k0fVar = (k0f) listIterator.next();
                for (int i6 = 0; i6 < k0fVar.a; i6++) {
                    if (k0fVar.e[i6] && (xu3Var = k0fVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (xu3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = lbf.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= xu3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = xu3Var.a[i7].b;
                    if (uuid.equals(i71.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(i71.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(i71.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (gj2Var.y(1011)) {
            this.U++;
        }
        o94 o94Var = this.I;
        if (o94Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = o94Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                ua9Var = new ua9(20, 0, (byte) 1);
            } else {
                if (o94Var instanceof o94) {
                    z = o94Var.d == 1;
                    i = o94Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = o94Var.getCause();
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
                            ua9Var = new ua9(35, 0, (byte) 1);
                        } else if (i == 3) {
                            ua9Var = new ua9(15, 0, (byte) 1);
                        } else if (i == 2) {
                            ua9Var = new ua9(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                        this.b.execute(new Runnable() { // from class: h17
                            @Override // java.lang.Runnable
                            public final void run() {
                                k17.this.j(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof qu6) {
                        b6 = 13;
                        ua9Var2 = new ua9(13, lbf.D(((qu6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof ou6) {
                            ua9Var = new ua9(14, ((ou6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            ua9Var = new ua9(14, 0, (byte) 1);
                        } else if (cause instanceof w50) {
                            ua9Var = new ua9(17, 0, (byte) 1);
                        } else if (cause instanceof z50) {
                            ua9Var2 = new ua9(18, ((z50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (lbf.C(errorCode)) {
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
                            ua9Var2 = new ua9(i9, errorCode, (byte) 1);
                        } else {
                            ua9Var = new ua9(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                        this.b.execute(new Runnable() { // from class: h17
                            @Override // java.lang.Runnable
                            public final void run() {
                                k17.this.j(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    ua9Var = ua9Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                    this.b.execute(new Runnable() { // from class: h17
                        @Override // java.lang.Runnable
                        public final void run() {
                            k17.this.j(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof cp5) {
                    ua9Var = new ua9(5, ((cp5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof bp5) || (cause instanceof u88)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        ua9Var = new ua9(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof ap5;
                        if (z3 || (cause instanceof d7f)) {
                            b7 = 9;
                            if (wx2.g(context).h() == 1) {
                                ua9Var = new ua9(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    ua9Var = new ua9(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        ua9Var = new ua9(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((ap5) cause).b == 1) {
                                            ua9Var = new ua9(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            ua9Var = new ua9(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                                this.b.execute(new Runnable() { // from class: h17
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        k17.this.j(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            ua9Var = new ua9(21, 0, (byte) 1);
                        } else if (cause instanceof yu3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = lbf.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (lbf.C(D)) {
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
                                ua9Var = new ua9(i2, D, (byte) 1);
                            } else {
                                ua9Var = cause3 instanceof MediaDrmResetException ? new ua9(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new ua9(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new ua9(29, 0, (byte) 1) : cause3 instanceof d9f ? new ua9(23, 0, (byte) 1) : cause3 instanceof ed3 ? new ua9(28, 0, (byte) 1) : new ua9(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof of4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            ua9Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new ua9(32, 0, (byte) 1) : new ua9(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            ua9Var = new ua9(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                        this.b.execute(new Runnable() { // from class: h17
                            @Override // java.lang.Runnable
                            public final void run() {
                                k17.this.j(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
                    this.b.execute(new Runnable() { // from class: h17
                        @Override // java.lang.Runnable
                        public final void run() {
                            k17.this.j(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ua9Var.b).setSubErrorCode(ua9Var.c).setException(o94Var).build();
            this.b.execute(new Runnable() { // from class: h17
                @Override // java.lang.Runnable
                public final void run() {
                    k17.this.j(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (gj2Var.y(i3)) {
            l0f f0 = fa4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    et4Var = null;
                } else {
                    et4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, et4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = et4Var;
                    q(0, elapsedRealtime, et4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, et4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = et4Var;
                    q(2, elapsedRealtime, et4Var, i12);
                }
                r9 = et4Var;
                if (c(this.J)) {
                    wq wqVar = this.J;
                    et4 et4Var2 = (et4) wqVar.c;
                    if (et4Var2.B != -1) {
                        int i13 = wqVar.b;
                        if (!Objects.equals(this.M, et4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = et4Var2;
                            q(1, elapsedRealtime, et4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (c(this.K)) {
                    wq wqVar2 = this.K;
                    et4 et4Var3 = (et4) wqVar2.c;
                    int i15 = wqVar2.b;
                    if (!Objects.equals(this.N, et4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = et4Var3;
                        q(0, elapsedRealtime, et4Var3, i16);
                    }
                    this.K = r9;
                }
                if (c(this.L)) {
                    wq wqVar3 = this.L;
                    et4 et4Var4 = (et4) wqVar3.c;
                    int i17 = wqVar3.b;
                    if (!Objects.equals(this.O, et4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = et4Var4;
                        q(2, elapsedRealtime, et4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (wx2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: g17
                        @Override // java.lang.Runnable
                        public final void run() {
                            k17.this.i(build3);
                        }
                    });
                }
                if (fa4Var.h() != 2) {
                    this.P = false;
                }
                if (fa4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (gj2Var.y(10)) {
                        this.R = true;
                    }
                }
                int h = fa4Var.h();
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
                            } else if (fa4Var.s()) {
                                if (fa4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (fa4Var.s()) {
                                    if (fa4Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: j17
                        @Override // java.lang.Runnable
                        public final void run() {
                            k17.this.k(build4);
                        }
                    });
                }
                if (gj2Var.y(1028)) {
                    return;
                }
                hf3 hf3Var2 = this.c;
                al alVar3 = (al) ((SparseArray) gj2Var.c).get(1028);
                alVar3.getClass();
                hf3Var2.b(alVar3);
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
        switch (wx2.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (fa4Var.h() != 2) {
        }
        if (fa4Var.U() != null) {
        }
        int h2 = fa4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (gj2Var.y(1028)) {
        }
    }

    @Override // bl
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override // bl
    public final void onSeekStarted(al alVar) {
    }
}
