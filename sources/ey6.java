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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ey6 implements dk {
    public f84 F;
    public xp G;
    public xp H;
    public xp I;
    public mr4 J;
    public mr4 K;
    public mr4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final me3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pe0.a();
    public final mzb f = new mzb();
    public final kzb h = new kzb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public ey6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        me3 me3Var = new me3();
        this.c = me3Var;
        me3Var.d = this;
    }

    public static ey6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new ey6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // dk
    public final void a(rx6 rx6Var) {
        this.N = rx6Var.a;
    }

    public final boolean b(xp xpVar) {
        String str;
        if (xpVar == null) {
            return false;
        }
        String str2 = (String) xpVar.d;
        me3 me3Var = this.c;
        synchronized (me3Var) {
            str = me3Var.f;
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
            this.b.execute(new Runnable() { // from class: cy6
                @Override // java.lang.Runnable
                public final void run() {
                    ey6.this.f(build);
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

    @Override // dk
    public final void j(ob3 ob3Var) {
        this.P += ob3Var.g;
        this.Q += ob3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [xp] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(t84 t84Var, y17 y17Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        e79 e79Var;
        e79 e79Var2;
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
        mr4 mr4Var;
        kt3 kt3Var;
        int i4;
        if (((nn4) y17Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((nn4) y17Var.b).a.size(); i5++) {
            int a = ((nn4) y17Var.b).a(i5);
            ck ckVar = (ck) ((SparseArray) y17Var.c).get(a);
            ckVar.getClass();
            me3 me3Var = this.c;
            if (a == 0) {
                synchronized (me3Var) {
                    me3Var.d.getClass();
                    nzb nzbVar = me3Var.e;
                    me3Var.e = ckVar.b;
                    Iterator it = me3Var.c.values().iterator();
                    while (it.hasNext()) {
                        le3 le3Var = (le3) it.next();
                        if (!le3Var.b(nzbVar, me3Var.e) || le3Var.a(ckVar)) {
                            it.remove();
                            if (le3Var.a.equals(me3Var.f)) {
                                me3Var.a(le3Var);
                            }
                            if (le3Var.e) {
                                me3Var.d.p(ckVar, le3Var.a);
                            }
                        }
                    }
                    me3Var.e(ckVar);
                }
            } else if (a == 11) {
                me3Var.g(ckVar, this.x);
            } else {
                me3Var.f(ckVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (y17Var.w(0)) {
            ck ckVar2 = (ck) ((SparseArray) y17Var.c).get(0);
            ckVar2.getClass();
            if (this.w != null) {
                m(ckVar2.b, ckVar2.d);
            }
        }
        if (y17Var.w(2) && this.w != null) {
            ps5 listIterator = t84Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    kt3Var = null;
                    break;
                }
                q9c q9cVar = (q9c) listIterator.next();
                for (int i6 = 0; i6 < q9cVar.a; i6++) {
                    if (q9cVar.e[i6] && (kt3Var = q9cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (kt3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = wjc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= kt3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = kt3Var.a[i7].b;
                    if (uuid.equals(n61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(n61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(n61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (y17Var.w(1011)) {
            this.R++;
        }
        f84 f84Var = this.F;
        if (f84Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = f84Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                e79Var = new e79(20, 0, (byte) 1);
            } else {
                if (f84Var instanceof f84) {
                    z = f84Var.d == 1;
                    i = f84Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = f84Var.getCause();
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
                            e79Var = new e79(35, 0, (byte) 1);
                        } else if (i == 3) {
                            e79Var = new e79(15, 0, (byte) 1);
                        } else if (i == 2) {
                            e79Var = new e79(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: by6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ey6.this.h(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof zq6) {
                        b6 = 13;
                        e79Var2 = new e79(13, wjc.B(((zq6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof xq6) {
                            e79Var = new e79(14, ((xq6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            e79Var = new e79(14, 0, (byte) 1);
                        } else if (cause instanceof r40) {
                            e79Var = new e79(17, 0, (byte) 1);
                        } else if (cause instanceof u40) {
                            e79Var2 = new e79(18, ((u40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (wjc.A(errorCode)) {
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
                            e79Var2 = new e79(i9, errorCode, (byte) 1);
                        } else {
                            e79Var = new e79(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: by6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ey6.this.h(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    e79Var = e79Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                    this.b.execute(new Runnable() { // from class: by6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ey6.this.h(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof qm5) {
                    e79Var = new e79(5, ((qm5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof pm5) || (cause instanceof o48)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        e79Var = new e79(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof om5;
                        if (z3 || (cause instanceof zfc)) {
                            b7 = 9;
                            if (vx2.g(context).h() == 1) {
                                e79Var = new e79(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    e79Var = new e79(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        e79Var = new e79(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((om5) cause).b == 1) {
                                            e79Var = new e79(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            e79Var = new e79(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                                this.b.execute(new Runnable() { // from class: by6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ey6.this.h(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            e79Var = new e79(21, 0, (byte) 1);
                        } else if (cause instanceof lt3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = wjc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (wjc.A(B)) {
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
                                e79Var = new e79(i2, B, (byte) 1);
                            } else {
                                e79Var = cause3 instanceof MediaDrmResetException ? new e79(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new e79(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new e79(29, 0, (byte) 1) : cause3 instanceof vhc ? new e79(23, 0, (byte) 1) : cause3 instanceof tc3 ? new e79(28, 0, (byte) 1) : new e79(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof xd4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            e79Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new e79(32, 0, (byte) 1) : new e79(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            e79Var = new e79(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: by6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ey6.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
                    this.b.execute(new Runnable() { // from class: by6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ey6.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e79Var.b).setSubErrorCode(e79Var.c).setException(f84Var).build();
            this.b.execute(new Runnable() { // from class: by6
                @Override // java.lang.Runnable
                public final void run() {
                    ey6.this.h(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (y17Var.w(i3)) {
            r9c f0 = t84Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    mr4Var = null;
                } else {
                    mr4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, mr4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = mr4Var;
                    q(0, elapsedRealtime, mr4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, mr4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = mr4Var;
                    q(2, elapsedRealtime, mr4Var, i12);
                }
                r9 = mr4Var;
                if (b(this.G)) {
                    xp xpVar = this.G;
                    mr4 mr4Var2 = (mr4) xpVar.c;
                    if (mr4Var2.B != -1) {
                        int i13 = xpVar.b;
                        if (!Objects.equals(this.J, mr4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = mr4Var2;
                            q(1, elapsedRealtime, mr4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (b(this.H)) {
                    xp xpVar2 = this.H;
                    mr4 mr4Var3 = (mr4) xpVar2.c;
                    int i15 = xpVar2.b;
                    if (!Objects.equals(this.K, mr4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = mr4Var3;
                        q(0, elapsedRealtime, mr4Var3, i16);
                    }
                    this.H = r9;
                }
                if (b(this.I)) {
                    xp xpVar3 = this.I;
                    mr4 mr4Var4 = (mr4) xpVar3.c;
                    int i17 = xpVar3.b;
                    if (!Objects.equals(this.L, mr4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = mr4Var4;
                        q(2, elapsedRealtime, mr4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (vx2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: ay6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ey6.this.g(build3);
                        }
                    });
                }
                if (t84Var.h() != 2) {
                    this.M = false;
                }
                if (t84Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (y17Var.w(10)) {
                        this.O = true;
                    }
                }
                int h = t84Var.h();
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
                            } else if (t84Var.s()) {
                                if (t84Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (t84Var.s()) {
                                    if (t84Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: dy6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ey6.this.i(build4);
                        }
                    });
                }
                if (y17Var.w(1028)) {
                    return;
                }
                me3 me3Var2 = this.c;
                ck ckVar3 = (ck) ((SparseArray) y17Var.c).get(1028);
                ckVar3.getClass();
                me3Var2.b(ckVar3);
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
        switch (vx2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (t84Var.h() != 2) {
        }
        if (t84Var.U() != null) {
        }
        int h2 = t84Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (y17Var.w(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(nzb nzbVar, d47 d47Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (d47Var == null || (b = nzbVar.b(d47Var.a)) == -1) {
            return;
        }
        kzb kzbVar = this.h;
        int i = 0;
        nzbVar.f(b, kzbVar, false);
        int i2 = kzbVar.c;
        mzb mzbVar = this.f;
        nzbVar.n(i2, mzbVar);
        ix6 ix6Var = mzbVar.b.b;
        if (ix6Var != null) {
            int M = wjc.M(ix6Var.a, ix6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (mzbVar.l != -9223372036854775807L && !mzbVar.j && !mzbVar.h && !mzbVar.a()) {
            builder.setMediaDurationMillis(wjc.i0(mzbVar.l));
        }
        builder.setPlaybackType(mzbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // dk
    public final void n(ck ckVar, int i, long j) {
        d47 d47Var = ckVar.d;
        if (d47Var != null) {
            String d = this.c.d(ckVar.b, d47Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(ck ckVar, String str) {
        d47 d47Var = ckVar.d;
        if (d47Var == null || !d47Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(ckVar.b, d47Var);
        }
    }

    public final void p(ck ckVar, String str) {
        d47 d47Var = ckVar.d;
        if ((d47Var == null || !d47Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, mr4 mr4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (mr4Var != null) {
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
            String str = mr4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = mr4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = mr4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = mr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = mr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = mr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = mr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = mr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = mr4Var.d;
            if (str4 != null) {
                String str5 = wjc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = mr4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: zx6
            @Override // java.lang.Runnable
            public final void run() {
                ey6.this.l(build);
            }
        });
    }

    @Override // dk
    public final void s(ync yncVar) {
        xp xpVar = this.G;
        if (xpVar != null) {
            mr4 mr4Var = (mr4) xpVar.c;
            if (mr4Var.B == -1) {
                lr4 a = mr4Var.a();
                a.z = yncVar.a;
                a.A = yncVar.b;
                this.G = new xp(new mr4(a), xpVar.b, (String) xpVar.d);
            }
        }
    }

    @Override // dk
    public final void u(f84 f84Var) {
        this.F = f84Var;
    }

    @Override // dk
    public final void w(ck ckVar, rx6 rx6Var) {
        d47 d47Var = ckVar.d;
        if (d47Var != null) {
            mr4 mr4Var = rx6Var.c;
            mr4Var.getClass();
            int i = rx6Var.d;
            nzb nzbVar = ckVar.b;
            d47Var.getClass();
            xp xpVar = new xp(mr4Var, i, this.c.d(nzbVar, d47Var));
            int i2 = rx6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = xpVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = xpVar;
                    return;
                }
            }
            this.G = xpVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dk
    public final void y(ck ckVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // dk
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // dk
    public final void onSeekStarted(ck ckVar) {
    }
}
