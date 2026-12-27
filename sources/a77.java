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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a77 implements ol {
    public cd4 I;
    public jr J;
    public jr K;
    public jr L;
    public cx4 M;
    public cx4 N;
    public cx4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final ai3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ig0.a();
    public final zvd f = new zvd();
    public final xvd h = new xvd();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public a77(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ai3 ai3Var = new ai3();
        this.c = ai3Var;
        ai3Var.d = this;
    }

    public static a77 c(Context context) {
        MediaMetricsManager g = po6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new a77(context, g.createPlaybackSession());
    }

    @Override // ol
    public final void a(p67 p67Var) {
        this.Q = p67Var.a;
    }

    public final boolean b(jr jrVar) {
        String str;
        if (jrVar == null) {
            return false;
        }
        String str2 = (String) jrVar.d;
        ai3 ai3Var = this.c;
        synchronized (ai3Var) {
            str = ai3Var.f;
        }
        return str2.equals(str);
    }

    public final void d() {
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
            this.b.execute(new Runnable() { // from class: y67
                @Override // java.lang.Runnable
                public final void run() {
                    a77.this.f(build);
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

    @Override // ol
    public final void i(qe3 qe3Var) {
        this.S += qe3Var.g;
        this.T += qe3Var.e;
    }

    @Override // ol
    public final void j(nl nlVar, int i, long j) {
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null) {
            String d = this.c.d(nlVar.b, xc7Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final /* synthetic */ void k(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override // ol
    public final void m(rme rmeVar) {
        jr jrVar = this.J;
        if (jrVar != null) {
            cx4 cx4Var = (cx4) jrVar.c;
            if (cx4Var.B == -1) {
                bx4 a = cx4Var.a();
                a.z = rmeVar.a;
                a.A = rmeVar.b;
                this.J = new jr(new cx4(a), jrVar.b, (String) jrVar.d);
            }
        }
    }

    public final void n(awd awdVar, xc7 xc7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (xc7Var == null || (b = awdVar.b(xc7Var.a)) == -1) {
            return;
        }
        xvd xvdVar = this.h;
        int i = 0;
        awdVar.f(b, xvdVar, false);
        int i2 = xvdVar.c;
        zvd zvdVar = this.f;
        awdVar.n(i2, zvdVar);
        g67 g67Var = zvdVar.b.b;
        if (g67Var != null) {
            int O = ghe.O(g67Var.a, g67Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (zvdVar.l != -9223372036854775807L && !zvdVar.j && !zvdVar.h && !zvdVar.a()) {
            builder.setMediaDurationMillis(ghe.n0(zvdVar.l));
        }
        builder.setPlaybackType(zvdVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // ol
    public final void o(cd4 cd4Var) {
        this.I = cd4Var;
    }

    public final void p(nl nlVar, String str) {
        xc7 xc7Var = nlVar.d;
        if (xc7Var == null || !xc7Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            n(nlVar.b, xc7Var);
        }
    }

    public final void q(nl nlVar, String str) {
        xc7 xc7Var = nlVar.d;
        if ((xc7Var == null || !xc7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, cx4 cx4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (cx4Var != null) {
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
            String str = cx4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = cx4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = cx4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = cx4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = cx4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = cx4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = cx4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = cx4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = cx4Var.d;
            if (str4 != null) {
                String str5 = ghe.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = cx4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: v67
            @Override // java.lang.Runnable
            public final void run() {
                a77.this.l(build);
            }
        });
    }

    @Override // ol
    public final void t(nl nlVar, p67 p67Var) {
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null) {
            cx4 cx4Var = p67Var.c;
            cx4Var.getClass();
            int i = p67Var.d;
            awd awdVar = nlVar.b;
            xc7Var.getClass();
            jr jrVar = new jr(cx4Var, i, this.c.d(awdVar, xc7Var));
            int i2 = p67Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.K = jrVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.L = jrVar;
                    return;
                }
            }
            this.J = jrVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ol
    public final void v(nl nlVar, int i) {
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
    /* JADX WARN: Type inference failed for: r9v16, types: [jr] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // ol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(td4 td4Var, sl2 sl2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        ai9 ai9Var;
        ai9 ai9Var2;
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
        cx4 cx4Var;
        xx3 xx3Var;
        int i4;
        if (((at4) sl2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((at4) sl2Var.b).a.size(); i5++) {
            int a = ((at4) sl2Var.b).a(i5);
            nl nlVar = (nl) ((SparseArray) sl2Var.c).get(a);
            nlVar.getClass();
            ai3 ai3Var = this.c;
            if (a == 0) {
                synchronized (ai3Var) {
                    ai3Var.d.getClass();
                    awd awdVar = ai3Var.e;
                    ai3Var.e = nlVar.b;
                    Iterator it = ai3Var.c.values().iterator();
                    while (it.hasNext()) {
                        zh3 zh3Var = (zh3) it.next();
                        if (!zh3Var.b(awdVar, ai3Var.e) || zh3Var.a(nlVar)) {
                            it.remove();
                            if (zh3Var.a.equals(ai3Var.f)) {
                                ai3Var.a(zh3Var);
                            }
                            if (zh3Var.e) {
                                ai3Var.d.q(nlVar, zh3Var.a);
                            }
                        }
                    }
                    ai3Var.e(nlVar);
                }
            } else if (a == 11) {
                ai3Var.g(nlVar, this.x);
            } else {
                ai3Var.f(nlVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (sl2Var.O(0)) {
            nl nlVar2 = (nl) ((SparseArray) sl2Var.c).get(0);
            nlVar2.getClass();
            if (this.w != null) {
                n(nlVar2.b, nlVar2.d);
            }
        }
        if (sl2Var.O(2) && this.w != null) {
            vv4 listIterator = td4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    xx3Var = null;
                    break;
                }
                f6e f6eVar = (f6e) listIterator.next();
                for (int i6 = 0; i6 < f6eVar.a; i6++) {
                    if (f6eVar.e[i6] && (xx3Var = f6eVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (xx3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = ghe.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= xx3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = xx3Var.a[i7].b;
                    if (uuid.equals(l81.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(l81.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(l81.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (sl2Var.O(1011)) {
            this.U++;
        }
        cd4 cd4Var = this.I;
        if (cd4Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = cd4Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                ai9Var = new ai9(20, 0, (byte) 1);
            } else {
                if (cd4Var instanceof cd4) {
                    z = cd4Var.d == 1;
                    i = cd4Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = cd4Var.getCause();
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
                            ai9Var = new ai9(35, 0, (byte) 1);
                        } else if (i == 3) {
                            ai9Var = new ai9(15, 0, (byte) 1);
                        } else if (i == 2) {
                            ai9Var = new ai9(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                        this.b.execute(new Runnable() { // from class: x67
                            @Override // java.lang.Runnable
                            public final void run() {
                                a77.this.h(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof h07) {
                        b6 = 13;
                        ai9Var2 = new ai9(13, ghe.D(((h07) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof f07) {
                            ai9Var = new ai9(14, ((f07) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            ai9Var = new ai9(14, 0, (byte) 1);
                        } else if (cause instanceof l60) {
                            ai9Var = new ai9(17, 0, (byte) 1);
                        } else if (cause instanceof o60) {
                            ai9Var2 = new ai9(18, ((o60) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (ghe.C(errorCode)) {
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
                            ai9Var2 = new ai9(i9, errorCode, (byte) 1);
                        } else {
                            ai9Var = new ai9(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                        this.b.execute(new Runnable() { // from class: x67
                            @Override // java.lang.Runnable
                            public final void run() {
                                a77.this.h(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    ai9Var = ai9Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                    this.b.execute(new Runnable() { // from class: x67
                        @Override // java.lang.Runnable
                        public final void run() {
                            a77.this.h(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof pu5) {
                    ai9Var = new ai9(5, ((pu5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof ou5) || (cause instanceof we8)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        ai9Var = new ai9(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof nu5;
                        if (z3 || (cause instanceof tce)) {
                            b7 = 9;
                            if (o03.g(context).h() == 1) {
                                ai9Var = new ai9(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    ai9Var = new ai9(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        ai9Var = new ai9(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((nu5) cause).b == 1) {
                                            ai9Var = new ai9(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            ai9Var = new ai9(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                                this.b.execute(new Runnable() { // from class: x67
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        a77.this.h(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            ai9Var = new ai9(21, 0, (byte) 1);
                        } else if (cause instanceof yx3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = ghe.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (ghe.C(D)) {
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
                                ai9Var = new ai9(i2, D, (byte) 1);
                            } else {
                                ai9Var = cause3 instanceof MediaDrmResetException ? new ai9(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new ai9(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new ai9(29, 0, (byte) 1) : cause3 instanceof vee ? new ai9(23, 0, (byte) 1) : cause3 instanceof ag3 ? new ai9(28, 0, (byte) 1) : new ai9(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof fj4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            ai9Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new ai9(32, 0, (byte) 1) : new ai9(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            ai9Var = new ai9(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                        this.b.execute(new Runnable() { // from class: x67
                            @Override // java.lang.Runnable
                            public final void run() {
                                a77.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
                    this.b.execute(new Runnable() { // from class: x67
                        @Override // java.lang.Runnable
                        public final void run() {
                            a77.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(ai9Var.b).setSubErrorCode(ai9Var.c).setException(cd4Var).build();
            this.b.execute(new Runnable() { // from class: x67
                @Override // java.lang.Runnable
                public final void run() {
                    a77.this.h(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (sl2Var.O(i3)) {
            g6e f0 = td4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    cx4Var = null;
                } else {
                    cx4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        r(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, cx4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = cx4Var;
                    r(0, elapsedRealtime, cx4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, cx4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = cx4Var;
                    r(2, elapsedRealtime, cx4Var, i12);
                }
                r9 = cx4Var;
                if (b(this.J)) {
                    jr jrVar = this.J;
                    cx4 cx4Var2 = (cx4) jrVar.c;
                    if (cx4Var2.B != -1) {
                        int i13 = jrVar.b;
                        if (!Objects.equals(this.M, cx4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = cx4Var2;
                            r(1, elapsedRealtime, cx4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (b(this.K)) {
                    jr jrVar2 = this.K;
                    cx4 cx4Var3 = (cx4) jrVar2.c;
                    int i15 = jrVar2.b;
                    if (!Objects.equals(this.N, cx4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = cx4Var3;
                        r(0, elapsedRealtime, cx4Var3, i16);
                    }
                    this.K = r9;
                }
                if (b(this.L)) {
                    jr jrVar3 = this.L;
                    cx4 cx4Var4 = (cx4) jrVar3.c;
                    int i17 = jrVar3.b;
                    if (!Objects.equals(this.O, cx4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = cx4Var4;
                        r(2, elapsedRealtime, cx4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (o03.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: w67
                        @Override // java.lang.Runnable
                        public final void run() {
                            a77.this.g(build3);
                        }
                    });
                }
                if (td4Var.h() != 2) {
                    this.P = false;
                }
                if (td4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (sl2Var.O(10)) {
                        this.R = true;
                    }
                }
                int h = td4Var.h();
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
                            } else if (td4Var.s()) {
                                if (td4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (td4Var.s()) {
                                    if (td4Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: z67
                        @Override // java.lang.Runnable
                        public final void run() {
                            a77.this.k(build4);
                        }
                    });
                }
                if (sl2Var.O(1028)) {
                    return;
                }
                ai3 ai3Var2 = this.c;
                nl nlVar3 = (nl) ((SparseArray) sl2Var.c).get(1028);
                nlVar3.getClass();
                ai3Var2.b(nlVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (b(this.J)) {
        }
        if (b(this.K)) {
        }
        if (b(this.L)) {
        }
        switch (o03.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (td4Var.h() != 2) {
        }
        if (td4Var.U() != null) {
        }
        int h2 = td4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (sl2Var.O(1028)) {
        }
    }

    @Override // ol
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ol
    public final void onSeekStarted(nl nlVar) {
    }
}
