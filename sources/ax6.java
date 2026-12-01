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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ax6 implements uj {
    public l74 F;
    public jp G;
    public jp H;
    public jp I;
    public kq4 J;
    public kq4 K;
    public kq4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final td3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = be0.a();
    public final bxb f = new bxb();
    public final zwb h = new zwb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public ax6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        td3 td3Var = new td3();
        this.c = td3Var;
        td3Var.d = this;
    }

    public static ax6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new ax6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(jp jpVar) {
        String str;
        if (jpVar == null) {
            return false;
        }
        String str2 = (String) jpVar.d;
        td3 td3Var = this.c;
        synchronized (td3Var) {
            str = td3Var.f;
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
            this.b.execute(new Runnable() { // from class: yw6
                @Override // java.lang.Runnable
                public final void run() {
                    ax6.this.e(build);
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

    @Override // uj
    public final void h(nw6 nw6Var) {
        this.N = nw6Var.a;
    }

    public final /* synthetic */ void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // uj
    public final void j(va3 va3Var) {
        this.P += va3Var.g;
        this.Q += va3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [jp] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // uj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(z74 z74Var, u07 u07Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        c59 c59Var;
        c59 c59Var2;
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
        kq4 kq4Var;
        ps3 ps3Var;
        int i4;
        if (((km4) u07Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((km4) u07Var.b).a.size(); i5++) {
            int a = ((km4) u07Var.b).a(i5);
            tj tjVar = (tj) ((SparseArray) u07Var.c).get(a);
            tjVar.getClass();
            td3 td3Var = this.c;
            if (a == 0) {
                synchronized (td3Var) {
                    td3Var.d.getClass();
                    cxb cxbVar = td3Var.e;
                    td3Var.e = tjVar.b;
                    Iterator it = td3Var.c.values().iterator();
                    while (it.hasNext()) {
                        sd3 sd3Var = (sd3) it.next();
                        if (!sd3Var.b(cxbVar, td3Var.e) || sd3Var.a(tjVar)) {
                            it.remove();
                            if (sd3Var.a.equals(td3Var.f)) {
                                td3Var.a(sd3Var);
                            }
                            if (sd3Var.e) {
                                td3Var.d.p(tjVar, sd3Var.a);
                            }
                        }
                    }
                    td3Var.e(tjVar);
                }
            } else if (a == 11) {
                td3Var.g(tjVar, this.x);
            } else {
                td3Var.f(tjVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (u07Var.z(0)) {
            tj tjVar2 = (tj) ((SparseArray) u07Var.c).get(0);
            tjVar2.getClass();
            if (this.w != null) {
                m(tjVar2.b, tjVar2.d);
            }
        }
        if (u07Var.z(2) && this.w != null) {
            nr5 listIterator = z74Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    ps3Var = null;
                    break;
                }
                h7c h7cVar = (h7c) listIterator.next();
                for (int i6 = 0; i6 < h7cVar.a; i6++) {
                    if (h7cVar.e[i6] && (ps3Var = h7cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (ps3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = jhc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= ps3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = ps3Var.a[i7].b;
                    if (uuid.equals(a61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(a61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(a61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (u07Var.z(1011)) {
            this.R++;
        }
        l74 l74Var = this.F;
        if (l74Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = l74Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                c59Var = new c59(20, 0, (byte) 1);
            } else {
                if (l74Var instanceof l74) {
                    z = l74Var.d == 1;
                    i = l74Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = l74Var.getCause();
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
                            c59Var = new c59(35, 0, (byte) 1);
                        } else if (i == 3) {
                            c59Var = new c59(15, 0, (byte) 1);
                        } else if (i == 2) {
                            c59Var = new c59(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                        this.b.execute(new Runnable() { // from class: xw6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ax6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof up6) {
                        b6 = 13;
                        c59Var2 = new c59(13, jhc.B(((up6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof sp6) {
                            c59Var = new c59(14, ((sp6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            c59Var = new c59(14, 0, (byte) 1);
                        } else if (cause instanceof d40) {
                            c59Var = new c59(17, 0, (byte) 1);
                        } else if (cause instanceof g40) {
                            c59Var2 = new c59(18, ((g40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (jhc.A(errorCode)) {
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
                            c59Var2 = new c59(i9, errorCode, (byte) 1);
                        } else {
                            c59Var = new c59(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                        this.b.execute(new Runnable() { // from class: xw6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ax6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    c59Var = c59Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                    this.b.execute(new Runnable() { // from class: xw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ax6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof ol5) {
                    c59Var = new c59(5, ((ol5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof nl5) || (cause instanceof p28)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        c59Var = new c59(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof ml5;
                        if (z3 || (cause instanceof ndc)) {
                            b7 = 9;
                            if (cx2.g(context).h() == 1) {
                                c59Var = new c59(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    c59Var = new c59(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        c59Var = new c59(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((ml5) cause).b == 1) {
                                            c59Var = new c59(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            c59Var = new c59(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                                this.b.execute(new Runnable() { // from class: xw6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ax6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            c59Var = new c59(21, 0, (byte) 1);
                        } else if (cause instanceof qs3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = jhc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (jhc.A(B)) {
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
                                c59Var = new c59(i2, B, (byte) 1);
                            } else {
                                c59Var = cause3 instanceof MediaDrmResetException ? new c59(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new c59(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new c59(29, 0, (byte) 1) : cause3 instanceof jfc ? new c59(23, 0, (byte) 1) : cause3 instanceof ac3 ? new c59(28, 0, (byte) 1) : new c59(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof tc4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            c59Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new c59(32, 0, (byte) 1) : new c59(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            c59Var = new c59(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                        this.b.execute(new Runnable() { // from class: xw6
                            @Override // java.lang.Runnable
                            public final void run() {
                                ax6.this.g(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
                    this.b.execute(new Runnable() { // from class: xw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ax6.this.g(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(c59Var.b).setSubErrorCode(c59Var.c).setException(l74Var).build();
            this.b.execute(new Runnable() { // from class: xw6
                @Override // java.lang.Runnable
                public final void run() {
                    ax6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (u07Var.z(i3)) {
            i7c f0 = z74Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    kq4Var = null;
                } else {
                    kq4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, kq4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = kq4Var;
                    q(0, elapsedRealtime, kq4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, kq4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = kq4Var;
                    q(2, elapsedRealtime, kq4Var, i12);
                }
                r9 = kq4Var;
                if (a(this.G)) {
                    jp jpVar = this.G;
                    kq4 kq4Var2 = (kq4) jpVar.c;
                    if (kq4Var2.B != -1) {
                        int i13 = jpVar.b;
                        if (!Objects.equals(this.J, kq4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = kq4Var2;
                            q(1, elapsedRealtime, kq4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    jp jpVar2 = this.H;
                    kq4 kq4Var3 = (kq4) jpVar2.c;
                    int i15 = jpVar2.b;
                    if (!Objects.equals(this.K, kq4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = kq4Var3;
                        q(0, elapsedRealtime, kq4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    jp jpVar3 = this.I;
                    kq4 kq4Var4 = (kq4) jpVar3.c;
                    int i17 = jpVar3.b;
                    if (!Objects.equals(this.L, kq4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = kq4Var4;
                        q(2, elapsedRealtime, kq4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (cx2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: ww6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ax6.this.f(build3);
                        }
                    });
                }
                if (z74Var.h() != 2) {
                    this.M = false;
                }
                if (z74Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (u07Var.z(10)) {
                        this.O = true;
                    }
                }
                int h = z74Var.h();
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
                            } else if (z74Var.s()) {
                                if (z74Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (z74Var.s()) {
                                    if (z74Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: zw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ax6.this.i(build4);
                        }
                    });
                }
                if (u07Var.z(1028)) {
                    return;
                }
                td3 td3Var2 = this.c;
                tj tjVar3 = (tj) ((SparseArray) u07Var.c).get(1028);
                tjVar3.getClass();
                td3Var2.b(tjVar3);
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
        switch (cx2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (z74Var.h() != 2) {
        }
        if (z74Var.U() != null) {
        }
        int h2 = z74Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (u07Var.z(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(cxb cxbVar, z27 z27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (z27Var == null || (b = cxbVar.b(z27Var.a)) == -1) {
            return;
        }
        zwb zwbVar = this.h;
        int i = 0;
        cxbVar.f(b, zwbVar, false);
        int i2 = zwbVar.c;
        bxb bxbVar = this.f;
        cxbVar.n(i2, bxbVar);
        ew6 ew6Var = bxbVar.b.b;
        if (ew6Var != null) {
            int M = jhc.M(ew6Var.a, ew6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (bxbVar.l != -9223372036854775807L && !bxbVar.j && !bxbVar.h && !bxbVar.a()) {
            builder.setMediaDurationMillis(jhc.i0(bxbVar.l));
        }
        builder.setPlaybackType(bxbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // uj
    public final void n(tj tjVar, int i, long j) {
        z27 z27Var = tjVar.d;
        if (z27Var != null) {
            String d = this.c.d(tjVar.b, z27Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(tj tjVar, String str) {
        z27 z27Var = tjVar.d;
        if (z27Var == null || !z27Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(tjVar.b, z27Var);
        }
    }

    public final void p(tj tjVar, String str) {
        z27 z27Var = tjVar.d;
        if ((z27Var == null || !z27Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, kq4 kq4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (kq4Var != null) {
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
            String str = kq4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = kq4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = kq4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = kq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = kq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = kq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = kq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = kq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = kq4Var.d;
            if (str4 != null) {
                String str5 = jhc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = kq4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: vw6
            @Override // java.lang.Runnable
            public final void run() {
                ax6.this.l(build);
            }
        });
    }

    @Override // uj
    public final void s(klc klcVar) {
        jp jpVar = this.G;
        if (jpVar != null) {
            kq4 kq4Var = (kq4) jpVar.c;
            if (kq4Var.B == -1) {
                jq4 a = kq4Var.a();
                a.z = klcVar.a;
                a.A = klcVar.b;
                this.G = new jp(new kq4(a), jpVar.b, (String) jpVar.d);
            }
        }
    }

    @Override // uj
    public final void u(l74 l74Var) {
        this.F = l74Var;
    }

    @Override // uj
    public final void w(tj tjVar, nw6 nw6Var) {
        z27 z27Var = tjVar.d;
        if (z27Var != null) {
            kq4 kq4Var = nw6Var.c;
            kq4Var.getClass();
            int i = nw6Var.d;
            cxb cxbVar = tjVar.b;
            z27Var.getClass();
            jp jpVar = new jp(kq4Var, i, this.c.d(cxbVar, z27Var));
            int i2 = nw6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = jpVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = jpVar;
                    return;
                }
            }
            this.G = jpVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uj
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // uj
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override // uj
    public final void onSeekStarted(tj tjVar) {
    }
}
