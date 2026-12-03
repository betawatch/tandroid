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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tx6 implements dk {
    public g84 F;
    public xp G;
    public xp H;
    public xp I;
    public er4 J;
    public er4 K;
    public er4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final ne3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pe0.a();
    public final vxb f = new vxb();
    public final txb h = new txb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public tx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ne3 ne3Var = new ne3();
        this.c = ne3Var;
        ne3Var.d = this;
    }

    public static tx6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new tx6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(xp xpVar) {
        String str;
        if (xpVar == null) {
            return false;
        }
        String str2 = (String) xpVar.d;
        ne3 ne3Var = this.c;
        synchronized (ne3Var) {
            str = ne3Var.f;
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
            this.b.execute(new Runnable() { // from class: rx6
                @Override // java.lang.Runnable
                public final void run() {
                    tx6.this.e(build);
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

    @Override // dk
    public final void h(hx6 hx6Var) {
        this.N = hx6Var.a;
    }

    public final /* synthetic */ void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // dk
    public final void j(pb3 pb3Var) {
        this.P += pb3Var.g;
        this.Q += pb3Var.e;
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
    public final void k(u84 u84Var, o17 o17Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        w59 w59Var;
        w59 w59Var2;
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
        er4 er4Var;
        jt3 jt3Var;
        int i4;
        if (((dn4) o17Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((dn4) o17Var.b).a.size(); i5++) {
            int a = ((dn4) o17Var.b).a(i5);
            ck ckVar = (ck) ((SparseArray) o17Var.c).get(a);
            ckVar.getClass();
            ne3 ne3Var = this.c;
            if (a == 0) {
                synchronized (ne3Var) {
                    ne3Var.d.getClass();
                    wxb wxbVar = ne3Var.e;
                    ne3Var.e = ckVar.b;
                    Iterator it = ne3Var.c.values().iterator();
                    while (it.hasNext()) {
                        me3 me3Var = (me3) it.next();
                        if (!me3Var.b(wxbVar, ne3Var.e) || me3Var.a(ckVar)) {
                            it.remove();
                            if (me3Var.a.equals(ne3Var.f)) {
                                ne3Var.a(me3Var);
                            }
                            if (me3Var.e) {
                                ne3Var.d.p(ckVar, me3Var.a);
                            }
                        }
                    }
                    ne3Var.e(ckVar);
                }
            } else if (a == 11) {
                ne3Var.g(ckVar, this.x);
            } else {
                ne3Var.f(ckVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o17Var.z(0)) {
            ck ckVar2 = (ck) ((SparseArray) o17Var.c).get(0);
            ckVar2.getClass();
            if (this.w != null) {
                m(ckVar2.b, ckVar2.d);
            }
        }
        if (o17Var.z(2) && this.w != null) {
            is5 listIterator = u84Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    jt3Var = null;
                    break;
                }
                c8c c8cVar = (c8c) listIterator.next();
                for (int i6 = 0; i6 < c8cVar.a; i6++) {
                    if (c8cVar.e[i6] && (jt3Var = c8cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (jt3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = hic.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= jt3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = jt3Var.a[i7].b;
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
        if (o17Var.z(1011)) {
            this.R++;
        }
        g84 g84Var = this.F;
        if (g84Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = g84Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                w59Var = new w59(20, 0, (byte) 1);
            } else {
                if (g84Var instanceof g84) {
                    z = g84Var.d == 1;
                    i = g84Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = g84Var.getCause();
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
                            w59Var = new w59(35, 0, (byte) 1);
                        } else if (i == 3) {
                            w59Var = new w59(15, 0, (byte) 1);
                        } else if (i == 2) {
                            w59Var = new w59(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                        this.b.execute(new Runnable() { // from class: qx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tx6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof oq6) {
                        b6 = 13;
                        w59Var2 = new w59(13, hic.B(((oq6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof mq6) {
                            w59Var = new w59(14, ((mq6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            w59Var = new w59(14, 0, (byte) 1);
                        } else if (cause instanceof r40) {
                            w59Var = new w59(17, 0, (byte) 1);
                        } else if (cause instanceof u40) {
                            w59Var2 = new w59(18, ((u40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (hic.A(errorCode)) {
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
                            w59Var2 = new w59(i9, errorCode, (byte) 1);
                        } else {
                            w59Var = new w59(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                        this.b.execute(new Runnable() { // from class: qx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tx6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    w59Var = w59Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                    this.b.execute(new Runnable() { // from class: qx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tx6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof jm5) {
                    w59Var = new w59(5, ((jm5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof im5) || (cause instanceof g38)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        w59Var = new w59(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof hm5;
                        if (z3 || (cause instanceof kec)) {
                            b7 = 9;
                            if (wx2.g(context).h() == 1) {
                                w59Var = new w59(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    w59Var = new w59(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        w59Var = new w59(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((hm5) cause).b == 1) {
                                            w59Var = new w59(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            w59Var = new w59(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                                this.b.execute(new Runnable() { // from class: qx6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        tx6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            w59Var = new w59(21, 0, (byte) 1);
                        } else if (cause instanceof kt3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = hic.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (hic.A(B)) {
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
                                w59Var = new w59(i2, B, (byte) 1);
                            } else {
                                w59Var = cause3 instanceof MediaDrmResetException ? new w59(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new w59(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new w59(29, 0, (byte) 1) : cause3 instanceof ggc ? new w59(23, 0, (byte) 1) : cause3 instanceof uc3 ? new w59(28, 0, (byte) 1) : new w59(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof od4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            w59Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new w59(32, 0, (byte) 1) : new w59(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            w59Var = new w59(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                        this.b.execute(new Runnable() { // from class: qx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                tx6.this.g(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
                    this.b.execute(new Runnable() { // from class: qx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tx6.this.g(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(g84Var).build();
            this.b.execute(new Runnable() { // from class: qx6
                @Override // java.lang.Runnable
                public final void run() {
                    tx6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (o17Var.z(i3)) {
            d8c f0 = u84Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    er4Var = null;
                } else {
                    er4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, er4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = er4Var;
                    q(0, elapsedRealtime, er4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, er4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = er4Var;
                    q(2, elapsedRealtime, er4Var, i12);
                }
                r9 = er4Var;
                if (a(this.G)) {
                    xp xpVar = this.G;
                    er4 er4Var2 = (er4) xpVar.c;
                    if (er4Var2.B != -1) {
                        int i13 = xpVar.b;
                        if (!Objects.equals(this.J, er4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = er4Var2;
                            q(1, elapsedRealtime, er4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    xp xpVar2 = this.H;
                    er4 er4Var3 = (er4) xpVar2.c;
                    int i15 = xpVar2.b;
                    if (!Objects.equals(this.K, er4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = er4Var3;
                        q(0, elapsedRealtime, er4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    xp xpVar3 = this.I;
                    er4 er4Var4 = (er4) xpVar3.c;
                    int i17 = xpVar3.b;
                    if (!Objects.equals(this.L, er4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = er4Var4;
                        q(2, elapsedRealtime, er4Var4, i18);
                    }
                    this.I = r9;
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
                if (b13 != this.E) {
                    this.E = b13;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b13).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: px6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tx6.this.f(build3);
                        }
                    });
                }
                if (u84Var.h() != 2) {
                    this.M = false;
                }
                if (u84Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (o17Var.z(10)) {
                        this.O = true;
                    }
                }
                int h = u84Var.h();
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
                            } else if (u84Var.s()) {
                                if (u84Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (u84Var.s()) {
                                    if (u84Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: sx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            tx6.this.i(build4);
                        }
                    });
                }
                if (o17Var.z(1028)) {
                    return;
                }
                ne3 ne3Var2 = this.c;
                ck ckVar3 = (ck) ((SparseArray) o17Var.c).get(1028);
                ckVar3.getClass();
                ne3Var2.b(ckVar3);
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
        switch (wx2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (u84Var.h() != 2) {
        }
        if (u84Var.U() != null) {
        }
        int h2 = u84Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (o17Var.z(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(wxb wxbVar, t37 t37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (t37Var == null || (b = wxbVar.b(t37Var.a)) == -1) {
            return;
        }
        txb txbVar = this.h;
        int i = 0;
        wxbVar.f(b, txbVar, false);
        int i2 = txbVar.c;
        vxb vxbVar = this.f;
        wxbVar.n(i2, vxbVar);
        yw6 yw6Var = vxbVar.b.b;
        if (yw6Var != null) {
            int M = hic.M(yw6Var.a, yw6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (vxbVar.l != -9223372036854775807L && !vxbVar.j && !vxbVar.h && !vxbVar.a()) {
            builder.setMediaDurationMillis(hic.i0(vxbVar.l));
        }
        builder.setPlaybackType(vxbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // dk
    public final void n(ck ckVar, int i, long j) {
        t37 t37Var = ckVar.d;
        if (t37Var != null) {
            String d = this.c.d(ckVar.b, t37Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(ck ckVar, String str) {
        t37 t37Var = ckVar.d;
        if (t37Var == null || !t37Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(ckVar.b, t37Var);
        }
    }

    public final void p(ck ckVar, String str) {
        t37 t37Var = ckVar.d;
        if ((t37Var == null || !t37Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, er4 er4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (er4Var != null) {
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
            String str = er4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = er4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = er4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = er4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = er4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = er4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = er4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = er4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = er4Var.d;
            if (str4 != null) {
                String str5 = hic.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = er4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: ox6
            @Override // java.lang.Runnable
            public final void run() {
                tx6.this.l(build);
            }
        });
    }

    @Override // dk
    public final void s(imc imcVar) {
        xp xpVar = this.G;
        if (xpVar != null) {
            er4 er4Var = (er4) xpVar.c;
            if (er4Var.B == -1) {
                dr4 a = er4Var.a();
                a.z = imcVar.a;
                a.A = imcVar.b;
                this.G = new xp(new er4(a), xpVar.b, (String) xpVar.d);
            }
        }
    }

    @Override // dk
    public final void u(g84 g84Var) {
        this.F = g84Var;
    }

    @Override // dk
    public final void w(ck ckVar, hx6 hx6Var) {
        t37 t37Var = ckVar.d;
        if (t37Var != null) {
            er4 er4Var = hx6Var.c;
            er4Var.getClass();
            int i = hx6Var.d;
            wxb wxbVar = ckVar.b;
            t37Var.getClass();
            xp xpVar = new xp(er4Var, i, this.c.d(wxbVar, t37Var));
            int i2 = hx6Var.b;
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
