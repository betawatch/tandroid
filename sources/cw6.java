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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cw6 implements vj {
    public p64 F;
    public kp G;
    public kp H;
    public kp I;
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
    public final zc3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = rd0.a();
    public final wvb f = new wvb();
    public final uvb h = new uvb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public cw6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        zc3 zc3Var = new zc3();
        this.c = zc3Var;
        zc3Var.d = this;
    }

    public static cw6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new cw6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(kp kpVar) {
        String str;
        if (kpVar == null) {
            return false;
        }
        String str2 = (String) kpVar.d;
        zc3 zc3Var = this.c;
        synchronized (zc3Var) {
            str = zc3Var.f;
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
            this.b.execute(new Runnable() { // from class: aw6
                @Override // java.lang.Runnable
                public final void run() {
                    cw6.this.e(build);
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

    @Override // vj
    public final void i(pv6 pv6Var) {
        this.N = pv6Var.a;
    }

    @Override // vj
    public final void j(ba3 ba3Var) {
        this.P += ba3Var.g;
        this.Q += ba3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [kp] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // vj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(d74 d74Var, vz6 vz6Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        a49 a49Var;
        a49 a49Var2;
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
        ur3 ur3Var;
        int i4;
        if (((ml4) vz6Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((ml4) vz6Var.b).a.size(); i5++) {
            int a = ((ml4) vz6Var.b).a(i5);
            uj ujVar = (uj) ((SparseArray) vz6Var.c).get(a);
            ujVar.getClass();
            zc3 zc3Var = this.c;
            if (a == 0) {
                synchronized (zc3Var) {
                    zc3Var.d.getClass();
                    xvb xvbVar = zc3Var.e;
                    zc3Var.e = ujVar.b;
                    Iterator it = zc3Var.c.values().iterator();
                    while (it.hasNext()) {
                        yc3 yc3Var = (yc3) it.next();
                        if (!yc3Var.b(xvbVar, zc3Var.e) || yc3Var.a(ujVar)) {
                            it.remove();
                            if (yc3Var.a.equals(zc3Var.f)) {
                                zc3Var.a(yc3Var);
                            }
                            if (yc3Var.e) {
                                zc3Var.d.p(ujVar, yc3Var.a);
                            }
                        }
                    }
                    zc3Var.e(ujVar);
                }
            } else if (a == 11) {
                zc3Var.g(ujVar, this.x);
            } else {
                zc3Var.f(ujVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (vz6Var.k(0)) {
            uj ujVar2 = (uj) ((SparseArray) vz6Var.c).get(0);
            ujVar2.getClass();
            if (this.w != null) {
                m(ujVar2.b, ujVar2.d);
            }
        }
        if (vz6Var.k(2) && this.w != null) {
            qq5 listIterator = d74Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    ur3Var = null;
                    break;
                }
                c6c c6cVar = (c6c) listIterator.next();
                for (int i6 = 0; i6 < c6cVar.a; i6++) {
                    if (c6cVar.e[i6] && (ur3Var = c6cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (ur3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = egc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= ur3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = ur3Var.a[i7].b;
                    if (uuid.equals(p51.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(p51.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(p51.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (vz6Var.k(1011)) {
            this.R++;
        }
        p64 p64Var = this.F;
        if (p64Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = p64Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                a49Var = new a49(20, 0, (byte) 1);
            } else {
                if (p64Var instanceof p64) {
                    z = p64Var.d == 1;
                    i = p64Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = p64Var.getCause();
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
                            a49Var = new a49(35, 0, (byte) 1);
                        } else if (i == 3) {
                            a49Var = new a49(15, 0, (byte) 1);
                        } else if (i == 2) {
                            a49Var = new a49(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                        this.b.execute(new Runnable() { // from class: zv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cw6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof vo6) {
                        b6 = 13;
                        a49Var2 = new a49(13, egc.B(((vo6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof to6) {
                            a49Var = new a49(14, ((to6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            a49Var = new a49(14, 0, (byte) 1);
                        } else if (cause instanceof t30) {
                            a49Var = new a49(17, 0, (byte) 1);
                        } else if (cause instanceof w30) {
                            a49Var2 = new a49(18, ((w30) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (egc.A(errorCode)) {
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
                            a49Var2 = new a49(i9, errorCode, (byte) 1);
                        } else {
                            a49Var = new a49(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                        this.b.execute(new Runnable() { // from class: zv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cw6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    a49Var = a49Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                    this.b.execute(new Runnable() { // from class: zv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof qk5) {
                    a49Var = new a49(5, ((qk5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof pk5) || (cause instanceof l18)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        a49Var = new a49(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof ok5;
                        if (z3 || (cause instanceof icc)) {
                            b7 = 9;
                            if (jw2.g(context).h() == 1) {
                                a49Var = new a49(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    a49Var = new a49(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        a49Var = new a49(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((ok5) cause).b == 1) {
                                            a49Var = new a49(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            a49Var = new a49(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                                this.b.execute(new Runnable() { // from class: zv6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        cw6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            a49Var = new a49(21, 0, (byte) 1);
                        } else if (cause instanceof vr3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = egc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (egc.A(B)) {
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
                                a49Var = new a49(i2, B, (byte) 1);
                            } else {
                                a49Var = cause3 instanceof MediaDrmResetException ? new a49(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new a49(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new a49(29, 0, (byte) 1) : cause3 instanceof eec ? new a49(23, 0, (byte) 1) : cause3 instanceof gb3 ? new a49(28, 0, (byte) 1) : new a49(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof xb4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            a49Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new a49(32, 0, (byte) 1) : new a49(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            a49Var = new a49(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                        this.b.execute(new Runnable() { // from class: zv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                cw6.this.g(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
                    this.b.execute(new Runnable() { // from class: zv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6.this.g(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a49Var.b).setSubErrorCode(a49Var.c).setException(p64Var).build();
            this.b.execute(new Runnable() { // from class: zv6
                @Override // java.lang.Runnable
                public final void run() {
                    cw6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (vz6Var.k(i3)) {
            d6c f0 = d74Var.f0();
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
                    kp kpVar = this.G;
                    np4 np4Var2 = (np4) kpVar.c;
                    if (np4Var2.B != -1) {
                        int i13 = kpVar.b;
                        if (!Objects.equals(this.J, np4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = np4Var2;
                            q(1, elapsedRealtime, np4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    kp kpVar2 = this.H;
                    np4 np4Var3 = (np4) kpVar2.c;
                    int i15 = kpVar2.b;
                    if (!Objects.equals(this.K, np4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = np4Var3;
                        q(0, elapsedRealtime, np4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    kp kpVar3 = this.I;
                    np4 np4Var4 = (np4) kpVar3.c;
                    int i17 = kpVar3.b;
                    if (!Objects.equals(this.L, np4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = np4Var4;
                        q(2, elapsedRealtime, np4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (jw2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: yv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6.this.f(build3);
                        }
                    });
                }
                if (d74Var.h() != 2) {
                    this.M = false;
                }
                if (d74Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (vz6Var.k(10)) {
                        this.O = true;
                    }
                }
                int h = d74Var.h();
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
                            } else if (d74Var.s()) {
                                if (d74Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (d74Var.s()) {
                                    if (d74Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: bw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            cw6.this.h(build4);
                        }
                    });
                }
                if (vz6Var.k(1028)) {
                    return;
                }
                zc3 zc3Var2 = this.c;
                uj ujVar3 = (uj) ((SparseArray) vz6Var.c).get(1028);
                ujVar3.getClass();
                zc3Var2.b(ujVar3);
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
        switch (jw2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (d74Var.h() != 2) {
        }
        if (d74Var.U() != null) {
        }
        int h2 = d74Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (vz6Var.k(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(xvb xvbVar, a27 a27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (a27Var == null || (b = xvbVar.b(a27Var.a)) == -1) {
            return;
        }
        uvb uvbVar = this.h;
        int i = 0;
        xvbVar.f(b, uvbVar, false);
        int i2 = uvbVar.c;
        wvb wvbVar = this.f;
        xvbVar.n(i2, wvbVar);
        gv6 gv6Var = wvbVar.b.b;
        if (gv6Var != null) {
            int M = egc.M(gv6Var.a, gv6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (wvbVar.l != -9223372036854775807L && !wvbVar.j && !wvbVar.h && !wvbVar.a()) {
            builder.setMediaDurationMillis(egc.i0(wvbVar.l));
        }
        builder.setPlaybackType(wvbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // vj
    public final void n(uj ujVar, int i, long j) {
        a27 a27Var = ujVar.d;
        if (a27Var != null) {
            String d = this.c.d(ujVar.b, a27Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(uj ujVar, String str) {
        a27 a27Var = ujVar.d;
        if (a27Var == null || !a27Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(ujVar.b, a27Var);
        }
    }

    public final void p(uj ujVar, String str) {
        a27 a27Var = ujVar.d;
        if ((a27Var == null || !a27Var.c()) && str.equals(this.s)) {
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
                String str5 = egc.a;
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
        this.b.execute(new Runnable() { // from class: xv6
            @Override // java.lang.Runnable
            public final void run() {
                cw6.this.l(build);
            }
        });
    }

    @Override // vj
    public final void s(fkc fkcVar) {
        kp kpVar = this.G;
        if (kpVar != null) {
            np4 np4Var = (np4) kpVar.c;
            if (np4Var.B == -1) {
                mp4 a = np4Var.a();
                a.z = fkcVar.a;
                a.A = fkcVar.b;
                this.G = new kp(new np4(a), kpVar.b, (String) kpVar.d);
            }
        }
    }

    @Override // vj
    public final void u(p64 p64Var) {
        this.F = p64Var;
    }

    @Override // vj
    public final void w(uj ujVar, pv6 pv6Var) {
        a27 a27Var = ujVar.d;
        if (a27Var != null) {
            np4 np4Var = pv6Var.c;
            np4Var.getClass();
            int i = pv6Var.d;
            xvb xvbVar = ujVar.b;
            a27Var.getClass();
            kp kpVar = new kp(np4Var, i, this.c.d(xvbVar, a27Var));
            int i2 = pv6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = kpVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = kpVar;
                    return;
                }
            }
            this.G = kpVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vj
    public final void y(uj ujVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // vj
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override // vj
    public final void onSeekStarted(uj ujVar) {
    }
}
