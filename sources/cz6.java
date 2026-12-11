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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cz6 implements ok {
    public m84 F;
    public jq G;
    public jq H;
    public jq I;
    public sr4 J;
    public sr4 K;
    public sr4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final ve3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ze0.a();
    public final i0c f = new i0c();
    public final g0c h = new g0c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public cz6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ve3 ve3Var = new ve3();
        this.c = ve3Var;
        ve3Var.d = this;
    }

    public static cz6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new cz6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // ok
    public final void a(qy6 qy6Var) {
        this.N = qy6Var.a;
    }

    public final boolean b(jq jqVar) {
        String str;
        if (jqVar == null) {
            return false;
        }
        String str2 = (String) jqVar.d;
        ve3 ve3Var = this.c;
        synchronized (ve3Var) {
            str = ve3Var.f;
        }
        return str2.equals(str);
    }

    public final void d() {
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
            this.b.execute(new Runnable() { // from class: az6
                @Override // java.lang.Runnable
                public final void run() {
                    cz6.this.f(build);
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

    public final LogSessionId e() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void f(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void g(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void h(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // ok
    public final void j(wb3 wb3Var) {
        this.P += wb3Var.g;
        this.Q += wb3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [jq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // ok
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(a94 a94Var, w27 w27Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        k89 k89Var;
        k89 k89Var2;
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
        sr4 sr4Var;
        qt3 qt3Var;
        int i4;
        if (((sn4) w27Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((sn4) w27Var.b).a.size(); i5++) {
            int a = ((sn4) w27Var.b).a(i5);
            nk nkVar = (nk) ((SparseArray) w27Var.c).get(a);
            nkVar.getClass();
            ve3 ve3Var = this.c;
            if (a == 0) {
                synchronized (ve3Var) {
                    ve3Var.d.getClass();
                    j0c j0cVar = ve3Var.e;
                    ve3Var.e = nkVar.b;
                    Iterator it = ve3Var.c.values().iterator();
                    while (it.hasNext()) {
                        ue3 ue3Var = (ue3) it.next();
                        if (!ue3Var.b(j0cVar, ve3Var.e) || ue3Var.a(nkVar)) {
                            it.remove();
                            if (ue3Var.a.equals(ve3Var.f)) {
                                ve3Var.a(ue3Var);
                            }
                            if (ue3Var.e) {
                                ve3Var.d.p(nkVar, ue3Var.a);
                            }
                        }
                    }
                    ve3Var.e(nkVar);
                }
            } else if (a == 11) {
                ve3Var.g(nkVar, this.x);
            } else {
                ve3Var.f(nkVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (w27Var.p(0)) {
            nk nkVar2 = (nk) ((SparseArray) w27Var.c).get(0);
            nkVar2.getClass();
            if (this.w != null) {
                m(nkVar2.b, nkVar2.d);
            }
        }
        if (w27Var.p(2) && this.w != null) {
            zt5 listIterator = a94Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    qt3Var = null;
                    break;
                }
                kac kacVar = (kac) listIterator.next();
                for (int i6 = 0; i6 < kacVar.a; i6++) {
                    if (kacVar.e[i6] && (qt3Var = kacVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (qt3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = nkc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= qt3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = qt3Var.a[i7].b;
                    if (uuid.equals(x61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(x61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(x61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (w27Var.p(1011)) {
            this.R++;
        }
        m84 m84Var = this.F;
        if (m84Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = m84Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                k89Var = new k89(20, 0, (byte) 1);
            } else {
                if (m84Var instanceof m84) {
                    z = m84Var.d == 1;
                    i = m84Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = m84Var.getCause();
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
                            k89Var = new k89(35, 0, (byte) 1);
                        } else if (i == 3) {
                            k89Var = new k89(15, 0, (byte) 1);
                        } else if (i == 2) {
                            k89Var = new k89(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                        this.b.execute(new Runnable() { // from class: zy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cz6.this.h(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof js6) {
                        b6 = 13;
                        k89Var2 = new k89(13, nkc.B(((js6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof hs6) {
                            k89Var = new k89(14, ((hs6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            k89Var = new k89(14, 0, (byte) 1);
                        } else if (cause instanceof b50) {
                            k89Var = new k89(17, 0, (byte) 1);
                        } else if (cause instanceof e50) {
                            k89Var2 = new k89(18, ((e50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (nkc.A(errorCode)) {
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
                            k89Var2 = new k89(i9, errorCode, (byte) 1);
                        } else {
                            k89Var = new k89(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                        this.b.execute(new Runnable() { // from class: zy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cz6.this.h(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    k89Var = k89Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                    this.b.execute(new Runnable() { // from class: zy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cz6.this.h(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof zn5) {
                    k89Var = new k89(5, ((zn5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof yn5) || (cause instanceof r58)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        k89Var = new k89(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof xn5;
                        if (z3 || (cause instanceof ogc)) {
                            b7 = 9;
                            if (cy2.g(context).h() == 1) {
                                k89Var = new k89(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    k89Var = new k89(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        k89Var = new k89(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((xn5) cause).b == 1) {
                                            k89Var = new k89(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            k89Var = new k89(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                                this.b.execute(new Runnable() { // from class: zy6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        cz6.this.h(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            k89Var = new k89(21, 0, (byte) 1);
                        } else if (cause instanceof rt3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = nkc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (nkc.A(B)) {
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
                                k89Var = new k89(i2, B, (byte) 1);
                            } else {
                                k89Var = cause3 instanceof MediaDrmResetException ? new k89(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new k89(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new k89(29, 0, (byte) 1) : cause3 instanceof mic ? new k89(23, 0, (byte) 1) : cause3 instanceof bd3 ? new k89(28, 0, (byte) 1) : new k89(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof ee4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            k89Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new k89(32, 0, (byte) 1) : new k89(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            k89Var = new k89(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                        this.b.execute(new Runnable() { // from class: zy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cz6.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
                    this.b.execute(new Runnable() { // from class: zy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cz6.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(k89Var.b).setSubErrorCode(k89Var.c).setException(m84Var).build();
            this.b.execute(new Runnable() { // from class: zy6
                @Override // java.lang.Runnable
                public final void run() {
                    cz6.this.h(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (w27Var.p(i3)) {
            lac f0 = a94Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    sr4Var = null;
                } else {
                    sr4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, sr4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = sr4Var;
                    q(0, elapsedRealtime, sr4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, sr4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = sr4Var;
                    q(2, elapsedRealtime, sr4Var, i12);
                }
                r9 = sr4Var;
                if (b(this.G)) {
                    jq jqVar = this.G;
                    sr4 sr4Var2 = (sr4) jqVar.c;
                    if (sr4Var2.B != -1) {
                        int i13 = jqVar.b;
                        if (!Objects.equals(this.J, sr4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = sr4Var2;
                            q(1, elapsedRealtime, sr4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (b(this.H)) {
                    jq jqVar2 = this.H;
                    sr4 sr4Var3 = (sr4) jqVar2.c;
                    int i15 = jqVar2.b;
                    if (!Objects.equals(this.K, sr4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = sr4Var3;
                        q(0, elapsedRealtime, sr4Var3, i16);
                    }
                    this.H = r9;
                }
                if (b(this.I)) {
                    jq jqVar3 = this.I;
                    sr4 sr4Var4 = (sr4) jqVar3.c;
                    int i17 = jqVar3.b;
                    if (!Objects.equals(this.L, sr4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = sr4Var4;
                        q(2, elapsedRealtime, sr4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (cy2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: yy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cz6.this.g(build3);
                        }
                    });
                }
                if (a94Var.h() != 2) {
                    this.M = false;
                }
                if (a94Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (w27Var.p(10)) {
                        this.O = true;
                    }
                }
                int h = a94Var.h();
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
                            } else if (a94Var.s()) {
                                if (a94Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (a94Var.s()) {
                                    if (a94Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: bz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cz6.this.i(build4);
                        }
                    });
                }
                if (w27Var.p(1028)) {
                    return;
                }
                ve3 ve3Var2 = this.c;
                nk nkVar3 = (nk) ((SparseArray) w27Var.c).get(1028);
                nkVar3.getClass();
                ve3Var2.b(nkVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (b(this.G)) {
        }
        if (b(this.H)) {
        }
        if (b(this.I)) {
        }
        switch (cy2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (a94Var.h() != 2) {
        }
        if (a94Var.U() != null) {
        }
        int h2 = a94Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (w27Var.p(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(j0c j0cVar, b57 b57Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (b57Var == null || (b = j0cVar.b(b57Var.a)) == -1) {
            return;
        }
        g0c g0cVar = this.h;
        int i = 0;
        j0cVar.f(b, g0cVar, false);
        int i2 = g0cVar.c;
        i0c i0cVar = this.f;
        j0cVar.n(i2, i0cVar);
        hy6 hy6Var = i0cVar.b.b;
        if (hy6Var != null) {
            int M = nkc.M(hy6Var.a, hy6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (i0cVar.l != -9223372036854775807L && !i0cVar.j && !i0cVar.h && !i0cVar.a()) {
            builder.setMediaDurationMillis(nkc.i0(i0cVar.l));
        }
        builder.setPlaybackType(i0cVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // ok
    public final void n(nk nkVar, int i, long j) {
        b57 b57Var = nkVar.d;
        if (b57Var != null) {
            String d = this.c.d(nkVar.b, b57Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(nk nkVar, String str) {
        b57 b57Var = nkVar.d;
        if (b57Var == null || !b57Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(nkVar.b, b57Var);
        }
    }

    public final void p(nk nkVar, String str) {
        b57 b57Var = nkVar.d;
        if ((b57Var == null || !b57Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, sr4 sr4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (sr4Var != null) {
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
            String str = sr4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = sr4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = sr4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = sr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = sr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = sr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = sr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = sr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = sr4Var.d;
            if (str4 != null) {
                String str5 = nkc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = sr4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: xy6
            @Override // java.lang.Runnable
            public final void run() {
                cz6.this.l(build);
            }
        });
    }

    @Override // ok
    public final void s(poc pocVar) {
        jq jqVar = this.G;
        if (jqVar != null) {
            sr4 sr4Var = (sr4) jqVar.c;
            if (sr4Var.B == -1) {
                rr4 a = sr4Var.a();
                a.z = pocVar.a;
                a.A = pocVar.b;
                this.G = new jq(new sr4(a), jqVar.b, (String) jqVar.d);
            }
        }
    }

    @Override // ok
    public final void u(m84 m84Var) {
        this.F = m84Var;
    }

    @Override // ok
    public final void w(nk nkVar, qy6 qy6Var) {
        b57 b57Var = nkVar.d;
        if (b57Var != null) {
            sr4 sr4Var = qy6Var.c;
            sr4Var.getClass();
            int i = qy6Var.d;
            j0c j0cVar = nkVar.b;
            b57Var.getClass();
            jq jqVar = new jq(sr4Var, i, this.c.d(j0cVar, b57Var));
            int i2 = qy6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = jqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = jqVar;
                    return;
                }
            }
            this.G = jqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ok
    public final void y(nk nkVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // ok
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override // ok
    public final void onSeekStarted(nk nkVar) {
    }
}
