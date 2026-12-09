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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oz6 implements pk {
    public n84 F;
    public jq G;
    public jq H;
    public jq I;
    public ur4 J;
    public ur4 K;
    public ur4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final xe3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ze0.a();
    public final n0c f = new n0c();
    public final l0c h = new l0c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public oz6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        xe3 xe3Var = new xe3();
        this.c = xe3Var;
        xe3Var.d = this;
    }

    public static oz6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new oz6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // pk
    public final void a(cz6 cz6Var) {
        this.N = cz6Var.a;
    }

    public final boolean b(jq jqVar) {
        String str;
        if (jqVar == null) {
            return false;
        }
        String str2 = (String) jqVar.d;
        xe3 xe3Var = this.c;
        synchronized (xe3Var) {
            str = xe3Var.f;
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
            this.b.execute(new Runnable() { // from class: mz6
                @Override // java.lang.Runnable
                public final void run() {
                    oz6.this.f(build);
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

    @Override // pk
    public final void j(yb3 yb3Var) {
        this.P += yb3Var.g;
        this.Q += yb3Var.e;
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
    @Override // pk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(b94 b94Var, i37 i37Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        t89 t89Var;
        t89 t89Var2;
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
        ur4 ur4Var;
        st3 st3Var;
        int i4;
        if (((tn4) i37Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((tn4) i37Var.b).a.size(); i5++) {
            int a = ((tn4) i37Var.b).a(i5);
            ok okVar = (ok) ((SparseArray) i37Var.c).get(a);
            okVar.getClass();
            xe3 xe3Var = this.c;
            if (a == 0) {
                synchronized (xe3Var) {
                    xe3Var.d.getClass();
                    o0c o0cVar = xe3Var.e;
                    xe3Var.e = okVar.b;
                    Iterator it = xe3Var.c.values().iterator();
                    while (it.hasNext()) {
                        we3 we3Var = (we3) it.next();
                        if (!we3Var.b(o0cVar, xe3Var.e) || we3Var.a(okVar)) {
                            it.remove();
                            if (we3Var.a.equals(xe3Var.f)) {
                                xe3Var.a(we3Var);
                            }
                            if (we3Var.e) {
                                xe3Var.d.p(okVar, we3Var.a);
                            }
                        }
                    }
                    xe3Var.e(okVar);
                }
            } else if (a == 11) {
                xe3Var.g(okVar, this.x);
            } else {
                xe3Var.f(okVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i37Var.r(0)) {
            ok okVar2 = (ok) ((SparseArray) i37Var.c).get(0);
            okVar2.getClass();
            if (this.w != null) {
                m(okVar2.b, okVar2.d);
            }
        }
        if (i37Var.r(2) && this.w != null) {
            au5 listIterator = b94Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    st3Var = null;
                    break;
                }
                qac qacVar = (qac) listIterator.next();
                for (int i6 = 0; i6 < qacVar.a; i6++) {
                    if (qacVar.e[i6] && (st3Var = qacVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (st3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = wkc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= st3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = st3Var.a[i7].b;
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
        if (i37Var.r(1011)) {
            this.R++;
        }
        n84 n84Var = this.F;
        if (n84Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = n84Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                t89Var = new t89(20, 0, (byte) 1);
            } else {
                if (n84Var instanceof n84) {
                    z = n84Var.d == 1;
                    i = n84Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = n84Var.getCause();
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
                            t89Var = new t89(35, 0, (byte) 1);
                        } else if (i == 3) {
                            t89Var = new t89(15, 0, (byte) 1);
                        } else if (i == 2) {
                            t89Var = new t89(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                        this.b.execute(new Runnable() { // from class: lz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                oz6.this.h(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof ks6) {
                        b6 = 13;
                        t89Var2 = new t89(13, wkc.B(((ks6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof is6) {
                            t89Var = new t89(14, ((is6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            t89Var = new t89(14, 0, (byte) 1);
                        } else if (cause instanceof b50) {
                            t89Var = new t89(17, 0, (byte) 1);
                        } else if (cause instanceof e50) {
                            t89Var2 = new t89(18, ((e50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (wkc.A(errorCode)) {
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
                            t89Var2 = new t89(i9, errorCode, (byte) 1);
                        } else {
                            t89Var = new t89(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                        this.b.execute(new Runnable() { // from class: lz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                oz6.this.h(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    t89Var = t89Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                    this.b.execute(new Runnable() { // from class: lz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            oz6.this.h(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof ao5) {
                    t89Var = new t89(5, ((ao5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof zn5) || (cause instanceof c68)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        t89Var = new t89(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof yn5;
                        if (z3 || (cause instanceof ahc)) {
                            b7 = 9;
                            if (fy2.g(context).h() == 1) {
                                t89Var = new t89(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    t89Var = new t89(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        t89Var = new t89(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((yn5) cause).b == 1) {
                                            t89Var = new t89(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            t89Var = new t89(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                                this.b.execute(new Runnable() { // from class: lz6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        oz6.this.h(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            t89Var = new t89(21, 0, (byte) 1);
                        } else if (cause instanceof tt3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = wkc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (wkc.A(B)) {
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
                                t89Var = new t89(i2, B, (byte) 1);
                            } else {
                                t89Var = cause3 instanceof MediaDrmResetException ? new t89(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new t89(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new t89(29, 0, (byte) 1) : cause3 instanceof wic ? new t89(23, 0, (byte) 1) : cause3 instanceof dd3 ? new t89(28, 0, (byte) 1) : new t89(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof fe4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            t89Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new t89(32, 0, (byte) 1) : new t89(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            t89Var = new t89(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                        this.b.execute(new Runnable() { // from class: lz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                oz6.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
                    this.b.execute(new Runnable() { // from class: lz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            oz6.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(t89Var.b).setSubErrorCode(t89Var.c).setException(n84Var).build();
            this.b.execute(new Runnable() { // from class: lz6
                @Override // java.lang.Runnable
                public final void run() {
                    oz6.this.h(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (i37Var.r(i3)) {
            rac f0 = b94Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    ur4Var = null;
                } else {
                    ur4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, ur4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = ur4Var;
                    q(0, elapsedRealtime, ur4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, ur4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = ur4Var;
                    q(2, elapsedRealtime, ur4Var, i12);
                }
                r9 = ur4Var;
                if (b(this.G)) {
                    jq jqVar = this.G;
                    ur4 ur4Var2 = (ur4) jqVar.c;
                    if (ur4Var2.B != -1) {
                        int i13 = jqVar.b;
                        if (!Objects.equals(this.J, ur4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = ur4Var2;
                            q(1, elapsedRealtime, ur4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (b(this.H)) {
                    jq jqVar2 = this.H;
                    ur4 ur4Var3 = (ur4) jqVar2.c;
                    int i15 = jqVar2.b;
                    if (!Objects.equals(this.K, ur4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = ur4Var3;
                        q(0, elapsedRealtime, ur4Var3, i16);
                    }
                    this.H = r9;
                }
                if (b(this.I)) {
                    jq jqVar3 = this.I;
                    ur4 ur4Var4 = (ur4) jqVar3.c;
                    int i17 = jqVar3.b;
                    if (!Objects.equals(this.L, ur4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = ur4Var4;
                        q(2, elapsedRealtime, ur4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (fy2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: kz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            oz6.this.g(build3);
                        }
                    });
                }
                if (b94Var.h() != 2) {
                    this.M = false;
                }
                if (b94Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (i37Var.r(10)) {
                        this.O = true;
                    }
                }
                int h = b94Var.h();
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
                            } else if (b94Var.s()) {
                                if (b94Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (b94Var.s()) {
                                    if (b94Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: nz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            oz6.this.i(build4);
                        }
                    });
                }
                if (i37Var.r(1028)) {
                    return;
                }
                xe3 xe3Var2 = this.c;
                ok okVar3 = (ok) ((SparseArray) i37Var.c).get(1028);
                okVar3.getClass();
                xe3Var2.b(okVar3);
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
        switch (fy2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (b94Var.h() != 2) {
        }
        if (b94Var.U() != null) {
        }
        int h2 = b94Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (i37Var.r(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(o0c o0cVar, n57 n57Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (n57Var == null || (b = o0cVar.b(n57Var.a)) == -1) {
            return;
        }
        l0c l0cVar = this.h;
        int i = 0;
        o0cVar.f(b, l0cVar, false);
        int i2 = l0cVar.c;
        n0c n0cVar = this.f;
        o0cVar.n(i2, n0cVar);
        ty6 ty6Var = n0cVar.b.b;
        if (ty6Var != null) {
            int M = wkc.M(ty6Var.a, ty6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (n0cVar.l != -9223372036854775807L && !n0cVar.j && !n0cVar.h && !n0cVar.a()) {
            builder.setMediaDurationMillis(wkc.i0(n0cVar.l));
        }
        builder.setPlaybackType(n0cVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // pk
    public final void n(ok okVar, int i, long j) {
        n57 n57Var = okVar.d;
        if (n57Var != null) {
            String d = this.c.d(okVar.b, n57Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(ok okVar, String str) {
        n57 n57Var = okVar.d;
        if (n57Var == null || !n57Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(okVar.b, n57Var);
        }
    }

    public final void p(ok okVar, String str) {
        n57 n57Var = okVar.d;
        if ((n57Var == null || !n57Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, ur4 ur4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (ur4Var != null) {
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
            String str = ur4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = ur4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = ur4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = ur4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = ur4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = ur4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = ur4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ur4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = ur4Var.d;
            if (str4 != null) {
                String str5 = wkc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = ur4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: jz6
            @Override // java.lang.Runnable
            public final void run() {
                oz6.this.l(build);
            }
        });
    }

    @Override // pk
    public final void s(zoc zocVar) {
        jq jqVar = this.G;
        if (jqVar != null) {
            ur4 ur4Var = (ur4) jqVar.c;
            if (ur4Var.B == -1) {
                tr4 a = ur4Var.a();
                a.z = zocVar.a;
                a.A = zocVar.b;
                this.G = new jq(new ur4(a), jqVar.b, (String) jqVar.d);
            }
        }
    }

    @Override // pk
    public final void u(n84 n84Var) {
        this.F = n84Var;
    }

    @Override // pk
    public final void w(ok okVar, cz6 cz6Var) {
        n57 n57Var = okVar.d;
        if (n57Var != null) {
            ur4 ur4Var = cz6Var.c;
            ur4Var.getClass();
            int i = cz6Var.d;
            o0c o0cVar = okVar.b;
            n57Var.getClass();
            jq jqVar = new jq(ur4Var, i, this.c.d(o0cVar, n57Var));
            int i2 = cz6Var.b;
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
    @Override // pk
    public final void y(ok okVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // pk
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // pk
    public final void onSeekStarted(ok okVar) {
    }
}
