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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jy6 implements jk {
    public j84 F;
    public cq G;
    public cq H;
    public cq I;
    public or4 J;
    public or4 K;
    public or4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final se3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ue0.a();
    public final tzb f = new tzb();
    public final rzb h = new rzb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public jy6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        se3 se3Var = new se3();
        this.c = se3Var;
        se3Var.d = this;
    }

    public static jy6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new jy6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // jk
    public final void a(xx6 xx6Var) {
        this.N = xx6Var.a;
    }

    public final boolean b(cq cqVar) {
        String str;
        if (cqVar == null) {
            return false;
        }
        String str2 = (String) cqVar.d;
        se3 se3Var = this.c;
        synchronized (se3Var) {
            str = se3Var.f;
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
            this.b.execute(new Runnable() { // from class: hy6
                @Override // java.lang.Runnable
                public final void run() {
                    jy6.this.f(build);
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

    @Override // jk
    public final void j(tb3 tb3Var) {
        this.P += tb3Var.g;
        this.Q += tb3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [cq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // jk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(x84 x84Var, e27 e27Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        n79 n79Var;
        n79 n79Var2;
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
        or4 or4Var;
        ot3 ot3Var;
        int i4;
        if (((on4) e27Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((on4) e27Var.b).a.size(); i5++) {
            int a = ((on4) e27Var.b).a(i5);
            ik ikVar = (ik) ((SparseArray) e27Var.c).get(a);
            ikVar.getClass();
            se3 se3Var = this.c;
            if (a == 0) {
                synchronized (se3Var) {
                    se3Var.d.getClass();
                    uzb uzbVar = se3Var.e;
                    se3Var.e = ikVar.b;
                    Iterator it = se3Var.c.values().iterator();
                    while (it.hasNext()) {
                        re3 re3Var = (re3) it.next();
                        if (!re3Var.b(uzbVar, se3Var.e) || re3Var.a(ikVar)) {
                            it.remove();
                            if (re3Var.a.equals(se3Var.f)) {
                                se3Var.a(re3Var);
                            }
                            if (re3Var.e) {
                                se3Var.d.p(ikVar, re3Var.a);
                            }
                        }
                    }
                    se3Var.e(ikVar);
                }
            } else if (a == 11) {
                se3Var.g(ikVar, this.x);
            } else {
                se3Var.f(ikVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (e27Var.t(0)) {
            ik ikVar2 = (ik) ((SparseArray) e27Var.c).get(0);
            ikVar2.getClass();
            if (this.w != null) {
                m(ikVar2.b, ikVar2.d);
            }
        }
        if (e27Var.t(2) && this.w != null) {
            ws5 listIterator = x84Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    ot3Var = null;
                    break;
                }
                w9c w9cVar = (w9c) listIterator.next();
                for (int i6 = 0; i6 < w9cVar.a; i6++) {
                    if (w9cVar.e[i6] && (ot3Var = w9cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (ot3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = dkc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= ot3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = ot3Var.a[i7].b;
                    if (uuid.equals(s61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(s61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(s61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (e27Var.t(1011)) {
            this.R++;
        }
        j84 j84Var = this.F;
        if (j84Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = j84Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                n79Var = new n79(20, 0, (byte) 1);
            } else {
                if (j84Var instanceof j84) {
                    z = j84Var.d == 1;
                    i = j84Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = j84Var.getCause();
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
                            n79Var = new n79(35, 0, (byte) 1);
                        } else if (i == 3) {
                            n79Var = new n79(15, 0, (byte) 1);
                        } else if (i == 2) {
                            n79Var = new n79(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                        this.b.execute(new Runnable() { // from class: gy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                jy6.this.h(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof fr6) {
                        b6 = 13;
                        n79Var2 = new n79(13, dkc.B(((fr6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof dr6) {
                            n79Var = new n79(14, ((dr6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            n79Var = new n79(14, 0, (byte) 1);
                        } else if (cause instanceof w40) {
                            n79Var = new n79(17, 0, (byte) 1);
                        } else if (cause instanceof z40) {
                            n79Var2 = new n79(18, ((z40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (dkc.A(errorCode)) {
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
                            n79Var2 = new n79(i9, errorCode, (byte) 1);
                        } else {
                            n79Var = new n79(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                        this.b.execute(new Runnable() { // from class: gy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                jy6.this.h(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    n79Var = n79Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                    this.b.execute(new Runnable() { // from class: gy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            jy6.this.h(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof wm5) {
                    n79Var = new n79(5, ((wm5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof vm5) || (cause instanceof u48)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        n79Var = new n79(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof um5;
                        if (z3 || (cause instanceof ggc)) {
                            b7 = 9;
                            if (ay2.g(context).h() == 1) {
                                n79Var = new n79(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    n79Var = new n79(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        n79Var = new n79(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((um5) cause).b == 1) {
                                            n79Var = new n79(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            n79Var = new n79(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                                this.b.execute(new Runnable() { // from class: gy6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        jy6.this.h(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            n79Var = new n79(21, 0, (byte) 1);
                        } else if (cause instanceof pt3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = dkc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (dkc.A(B)) {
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
                                n79Var = new n79(i2, B, (byte) 1);
                            } else {
                                n79Var = cause3 instanceof MediaDrmResetException ? new n79(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new n79(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new n79(29, 0, (byte) 1) : cause3 instanceof cic ? new n79(23, 0, (byte) 1) : cause3 instanceof yc3 ? new n79(28, 0, (byte) 1) : new n79(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof be4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            n79Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new n79(32, 0, (byte) 1) : new n79(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            n79Var = new n79(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                        this.b.execute(new Runnable() { // from class: gy6
                            @Override // java.lang.Runnable
                            public final void run() {
                                jy6.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
                    this.b.execute(new Runnable() { // from class: gy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            jy6.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n79Var.b).setSubErrorCode(n79Var.c).setException(j84Var).build();
            this.b.execute(new Runnable() { // from class: gy6
                @Override // java.lang.Runnable
                public final void run() {
                    jy6.this.h(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (e27Var.t(i3)) {
            x9c f0 = x84Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    or4Var = null;
                } else {
                    or4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, or4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = or4Var;
                    q(0, elapsedRealtime, or4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, or4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = or4Var;
                    q(2, elapsedRealtime, or4Var, i12);
                }
                r9 = or4Var;
                if (b(this.G)) {
                    cq cqVar = this.G;
                    or4 or4Var2 = (or4) cqVar.c;
                    if (or4Var2.B != -1) {
                        int i13 = cqVar.b;
                        if (!Objects.equals(this.J, or4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = or4Var2;
                            q(1, elapsedRealtime, or4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (b(this.H)) {
                    cq cqVar2 = this.H;
                    or4 or4Var3 = (or4) cqVar2.c;
                    int i15 = cqVar2.b;
                    if (!Objects.equals(this.K, or4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = or4Var3;
                        q(0, elapsedRealtime, or4Var3, i16);
                    }
                    this.H = r9;
                }
                if (b(this.I)) {
                    cq cqVar3 = this.I;
                    or4 or4Var4 = (or4) cqVar3.c;
                    int i17 = cqVar3.b;
                    if (!Objects.equals(this.L, or4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = or4Var4;
                        q(2, elapsedRealtime, or4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (ay2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: fy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            jy6.this.g(build3);
                        }
                    });
                }
                if (x84Var.h() != 2) {
                    this.M = false;
                }
                if (x84Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (e27Var.t(10)) {
                        this.O = true;
                    }
                }
                int h = x84Var.h();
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
                            } else if (x84Var.s()) {
                                if (x84Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (x84Var.s()) {
                                    if (x84Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: iy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            jy6.this.i(build4);
                        }
                    });
                }
                if (e27Var.t(1028)) {
                    return;
                }
                se3 se3Var2 = this.c;
                ik ikVar3 = (ik) ((SparseArray) e27Var.c).get(1028);
                ikVar3.getClass();
                se3Var2.b(ikVar3);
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
        switch (ay2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (x84Var.h() != 2) {
        }
        if (x84Var.U() != null) {
        }
        int h2 = x84Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (e27Var.t(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(uzb uzbVar, j47 j47Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (j47Var == null || (b = uzbVar.b(j47Var.a)) == -1) {
            return;
        }
        rzb rzbVar = this.h;
        int i = 0;
        uzbVar.f(b, rzbVar, false);
        int i2 = rzbVar.c;
        tzb tzbVar = this.f;
        uzbVar.n(i2, tzbVar);
        ox6 ox6Var = tzbVar.b.b;
        if (ox6Var != null) {
            int M = dkc.M(ox6Var.a, ox6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (tzbVar.l != -9223372036854775807L && !tzbVar.j && !tzbVar.h && !tzbVar.a()) {
            builder.setMediaDurationMillis(dkc.i0(tzbVar.l));
        }
        builder.setPlaybackType(tzbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // jk
    public final void n(ik ikVar, int i, long j) {
        j47 j47Var = ikVar.d;
        if (j47Var != null) {
            String d = this.c.d(ikVar.b, j47Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(ik ikVar, String str) {
        j47 j47Var = ikVar.d;
        if (j47Var == null || !j47Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(ikVar.b, j47Var);
        }
    }

    public final void p(ik ikVar, String str) {
        j47 j47Var = ikVar.d;
        if ((j47Var == null || !j47Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, or4 or4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (or4Var != null) {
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
            String str = or4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = or4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = or4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = or4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = or4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = or4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = or4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = or4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = or4Var.d;
            if (str4 != null) {
                String str5 = dkc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = or4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: ey6
            @Override // java.lang.Runnable
            public final void run() {
                jy6.this.l(build);
            }
        });
    }

    @Override // jk
    public final void s(foc focVar) {
        cq cqVar = this.G;
        if (cqVar != null) {
            or4 or4Var = (or4) cqVar.c;
            if (or4Var.B == -1) {
                nr4 a = or4Var.a();
                a.z = focVar.a;
                a.A = focVar.b;
                this.G = new cq(new or4(a), cqVar.b, (String) cqVar.d);
            }
        }
    }

    @Override // jk
    public final void u(j84 j84Var) {
        this.F = j84Var;
    }

    @Override // jk
    public final void w(ik ikVar, xx6 xx6Var) {
        j47 j47Var = ikVar.d;
        if (j47Var != null) {
            or4 or4Var = xx6Var.c;
            or4Var.getClass();
            int i = xx6Var.d;
            uzb uzbVar = ikVar.b;
            j47Var.getClass();
            cq cqVar = new cq(or4Var, i, this.c.d(uzbVar, j47Var));
            int i2 = xx6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = cqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = cqVar;
                    return;
                }
            }
            this.G = cqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jk
    public final void y(ik ikVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // jk
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override // jk
    public final void onSeekStarted(ik ikVar) {
    }
}
