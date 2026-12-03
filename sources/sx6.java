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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sx6 implements ck {
    public f84 F;
    public wp G;
    public wp H;
    public wp I;
    public dr4 J;
    public dr4 K;
    public dr4 L;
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
    public final Executor b = oe0.a();
    public final wxb f = new wxb();
    public final uxb h = new uxb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public sx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        me3 me3Var = new me3();
        this.c = me3Var;
        me3Var.d = this;
    }

    public static sx6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new sx6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(wp wpVar) {
        String str;
        if (wpVar == null) {
            return false;
        }
        String str2 = (String) wpVar.d;
        me3 me3Var = this.c;
        synchronized (me3Var) {
            str = me3Var.f;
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
            this.b.execute(new Runnable() { // from class: qx6
                @Override // java.lang.Runnable
                public final void run() {
                    sx6.this.e(build);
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

    @Override // ck
    public final void h(gx6 gx6Var) {
        this.N = gx6Var.a;
    }

    public final /* synthetic */ void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // ck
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
    /* JADX WARN: Type inference failed for: r9v16, types: [wp] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // ck
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(t84 t84Var, n17 n17Var) {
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
        dr4 dr4Var;
        it3 it3Var;
        int i4;
        if (((dn4) n17Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((dn4) n17Var.b).a.size(); i5++) {
            int a = ((dn4) n17Var.b).a(i5);
            bk bkVar = (bk) ((SparseArray) n17Var.c).get(a);
            bkVar.getClass();
            me3 me3Var = this.c;
            if (a == 0) {
                synchronized (me3Var) {
                    me3Var.d.getClass();
                    xxb xxbVar = me3Var.e;
                    me3Var.e = bkVar.b;
                    Iterator it = me3Var.c.values().iterator();
                    while (it.hasNext()) {
                        le3 le3Var = (le3) it.next();
                        if (!le3Var.b(xxbVar, me3Var.e) || le3Var.a(bkVar)) {
                            it.remove();
                            if (le3Var.a.equals(me3Var.f)) {
                                me3Var.a(le3Var);
                            }
                            if (le3Var.e) {
                                me3Var.d.p(bkVar, le3Var.a);
                            }
                        }
                    }
                    me3Var.e(bkVar);
                }
            } else if (a == 11) {
                me3Var.g(bkVar, this.x);
            } else {
                me3Var.f(bkVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (n17Var.z(0)) {
            bk bkVar2 = (bk) ((SparseArray) n17Var.c).get(0);
            bkVar2.getClass();
            if (this.w != null) {
                m(bkVar2.b, bkVar2.d);
            }
        }
        if (n17Var.z(2) && this.w != null) {
            hs5 listIterator = t84Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    it3Var = null;
                    break;
                }
                c8c c8cVar = (c8c) listIterator.next();
                for (int i6 = 0; i6 < c8cVar.a; i6++) {
                    if (c8cVar.e[i6] && (it3Var = c8cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (it3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = hic.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= it3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = it3Var.a[i7].b;
                    if (uuid.equals(m61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(m61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(m61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (n17Var.z(1011)) {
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
                w59Var = new w59(20, 0, (byte) 1);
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
                            w59Var = new w59(35, 0, (byte) 1);
                        } else if (i == 3) {
                            w59Var = new w59(15, 0, (byte) 1);
                        } else if (i == 2) {
                            w59Var = new w59(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: px6
                            @Override // java.lang.Runnable
                            public final void run() {
                                sx6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof nq6) {
                        b6 = 13;
                        w59Var2 = new w59(13, hic.B(((nq6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof lq6) {
                            w59Var = new w59(14, ((lq6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            w59Var = new w59(14, 0, (byte) 1);
                        } else if (cause instanceof q40) {
                            w59Var = new w59(17, 0, (byte) 1);
                        } else if (cause instanceof t40) {
                            w59Var2 = new w59(18, ((t40) cause).a, (byte) 1);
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
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: px6
                            @Override // java.lang.Runnable
                            public final void run() {
                                sx6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    w59Var = w59Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                    this.b.execute(new Runnable() { // from class: px6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sx6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof im5) {
                    w59Var = new w59(5, ((im5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof hm5) || (cause instanceof g38)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        w59Var = new w59(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof gm5;
                        if (z3 || (cause instanceof kec)) {
                            b7 = 9;
                            if (vx2.g(context).h() == 1) {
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
                                        if (z3 && ((gm5) cause).b == 1) {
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
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                                this.b.execute(new Runnable() { // from class: px6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        sx6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            w59Var = new w59(21, 0, (byte) 1);
                        } else if (cause instanceof jt3) {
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
                                w59Var = cause3 instanceof MediaDrmResetException ? new w59(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new w59(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new w59(29, 0, (byte) 1) : cause3 instanceof ggc ? new w59(23, 0, (byte) 1) : cause3 instanceof tc3 ? new w59(28, 0, (byte) 1) : new w59(30, 0, (byte) 1);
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
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                        this.b.execute(new Runnable() { // from class: px6
                            @Override // java.lang.Runnable
                            public final void run() {
                                sx6.this.g(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
                    this.b.execute(new Runnable() { // from class: px6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sx6.this.g(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(w59Var.b).setSubErrorCode(w59Var.c).setException(f84Var).build();
            this.b.execute(new Runnable() { // from class: px6
                @Override // java.lang.Runnable
                public final void run() {
                    sx6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (n17Var.z(i3)) {
            d8c f0 = t84Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    dr4Var = null;
                } else {
                    dr4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, dr4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = dr4Var;
                    q(0, elapsedRealtime, dr4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, dr4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = dr4Var;
                    q(2, elapsedRealtime, dr4Var, i12);
                }
                r9 = dr4Var;
                if (a(this.G)) {
                    wp wpVar = this.G;
                    dr4 dr4Var2 = (dr4) wpVar.c;
                    if (dr4Var2.B != -1) {
                        int i13 = wpVar.b;
                        if (!Objects.equals(this.J, dr4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = dr4Var2;
                            q(1, elapsedRealtime, dr4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    wp wpVar2 = this.H;
                    dr4 dr4Var3 = (dr4) wpVar2.c;
                    int i15 = wpVar2.b;
                    if (!Objects.equals(this.K, dr4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = dr4Var3;
                        q(0, elapsedRealtime, dr4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    wp wpVar3 = this.I;
                    dr4 dr4Var4 = (dr4) wpVar3.c;
                    int i17 = wpVar3.b;
                    if (!Objects.equals(this.L, dr4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = dr4Var4;
                        q(2, elapsedRealtime, dr4Var4, i18);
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
                    this.b.execute(new Runnable() { // from class: ox6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sx6.this.f(build3);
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
                    if (n17Var.z(10)) {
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
                    this.b.execute(new Runnable() { // from class: rx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            sx6.this.i(build4);
                        }
                    });
                }
                if (n17Var.z(1028)) {
                    return;
                }
                me3 me3Var2 = this.c;
                bk bkVar3 = (bk) ((SparseArray) n17Var.c).get(1028);
                bkVar3.getClass();
                me3Var2.b(bkVar3);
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
        if (n17Var.z(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(xxb xxbVar, s37 s37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (s37Var == null || (b = xxbVar.b(s37Var.a)) == -1) {
            return;
        }
        uxb uxbVar = this.h;
        int i = 0;
        xxbVar.f(b, uxbVar, false);
        int i2 = uxbVar.c;
        wxb wxbVar = this.f;
        xxbVar.n(i2, wxbVar);
        xw6 xw6Var = wxbVar.b.b;
        if (xw6Var != null) {
            int M = hic.M(xw6Var.a, xw6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (wxbVar.l != -9223372036854775807L && !wxbVar.j && !wxbVar.h && !wxbVar.a()) {
            builder.setMediaDurationMillis(hic.i0(wxbVar.l));
        }
        builder.setPlaybackType(wxbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // ck
    public final void n(bk bkVar, int i, long j) {
        s37 s37Var = bkVar.d;
        if (s37Var != null) {
            String d = this.c.d(bkVar.b, s37Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(bk bkVar, String str) {
        s37 s37Var = bkVar.d;
        if (s37Var == null || !s37Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(bkVar.b, s37Var);
        }
    }

    public final void p(bk bkVar, String str) {
        s37 s37Var = bkVar.d;
        if ((s37Var == null || !s37Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, dr4 dr4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (dr4Var != null) {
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
            String str = dr4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = dr4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = dr4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = dr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = dr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = dr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = dr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = dr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = dr4Var.d;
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
            float f = dr4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: nx6
            @Override // java.lang.Runnable
            public final void run() {
                sx6.this.l(build);
            }
        });
    }

    @Override // ck
    public final void s(imc imcVar) {
        wp wpVar = this.G;
        if (wpVar != null) {
            dr4 dr4Var = (dr4) wpVar.c;
            if (dr4Var.B == -1) {
                cr4 a = dr4Var.a();
                a.z = imcVar.a;
                a.A = imcVar.b;
                this.G = new wp(new dr4(a), wpVar.b, (String) wpVar.d);
            }
        }
    }

    @Override // ck
    public final void u(f84 f84Var) {
        this.F = f84Var;
    }

    @Override // ck
    public final void w(bk bkVar, gx6 gx6Var) {
        s37 s37Var = bkVar.d;
        if (s37Var != null) {
            dr4 dr4Var = gx6Var.c;
            dr4Var.getClass();
            int i = gx6Var.d;
            xxb xxbVar = bkVar.b;
            s37Var.getClass();
            wp wpVar = new wp(dr4Var, i, this.c.d(xxbVar, s37Var));
            int i2 = gx6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = wpVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = wpVar;
                    return;
                }
            }
            this.G = wpVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ck
    public final void y(bk bkVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // ck
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override // ck
    public final void onSeekStarted(bk bkVar) {
    }
}
