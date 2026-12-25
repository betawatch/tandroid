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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s67 implements ql {
    public hd4 I;
    public lr J;
    public lr K;
    public lr L;
    public gx4 M;
    public gx4 N;
    public gx4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final hi3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = lg0.a();
    public final kbc f = new kbc();
    public final ibc h = new ibc();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public s67(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        hi3 hi3Var = new hi3();
        this.c = hi3Var;
        hi3Var.d = this;
    }

    public static s67 c(Context context) {
        MediaMetricsManager g = to6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new s67(context, g.createPlaybackSession());
    }

    @Override // ql
    public final void a(h67 h67Var) {
        this.Q = h67Var.a;
    }

    public final boolean b(lr lrVar) {
        String str;
        if (lrVar == null) {
            return false;
        }
        String str2 = (String) lrVar.d;
        hi3 hi3Var = this.c;
        synchronized (hi3Var) {
            str = hi3Var.f;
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
            this.b.execute(new Runnable() { // from class: q67
                @Override // java.lang.Runnable
                public final void run() {
                    s67.this.f(build);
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

    @Override // ql
    public final void i(we3 we3Var) {
        this.S += we3Var.g;
        this.T += we3Var.e;
    }

    public final /* synthetic */ void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // ql
    public final void k(pl plVar, int i, long j) {
        qc7 qc7Var = plVar.d;
        if (qc7Var != null) {
            String d = this.c.d(plVar.b, qc7Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override // ql
    public final void m(a2d a2dVar) {
        lr lrVar = this.J;
        if (lrVar != null) {
            gx4 gx4Var = (gx4) lrVar.c;
            if (gx4Var.B == -1) {
                fx4 a = gx4Var.a();
                a.z = a2dVar.a;
                a.A = a2dVar.b;
                this.J = new lr(new gx4(a), lrVar.b, (String) lrVar.d);
            }
        }
    }

    public final void n(lbc lbcVar, qc7 qc7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (qc7Var == null || (b = lbcVar.b(qc7Var.a)) == -1) {
            return;
        }
        ibc ibcVar = this.h;
        int i = 0;
        lbcVar.f(b, ibcVar, false);
        int i2 = ibcVar.c;
        kbc kbcVar = this.f;
        lbcVar.n(i2, kbcVar);
        y57 y57Var = kbcVar.b.b;
        if (y57Var != null) {
            int O = swc.O(y57Var.a, y57Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (kbcVar.l != -9223372036854775807L && !kbcVar.j && !kbcVar.h && !kbcVar.a()) {
            builder.setMediaDurationMillis(swc.n0(kbcVar.l));
        }
        builder.setPlaybackType(kbcVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // ql
    public final void o(hd4 hd4Var) {
        this.I = hd4Var;
    }

    public final void p(pl plVar, String str) {
        qc7 qc7Var = plVar.d;
        if (qc7Var == null || !qc7Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            n(plVar.b, qc7Var);
        }
    }

    public final void q(pl plVar, String str) {
        qc7 qc7Var = plVar.d;
        if ((qc7Var == null || !qc7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, gx4 gx4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (gx4Var != null) {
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
            String str = gx4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = gx4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = gx4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = gx4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = gx4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = gx4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = gx4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = gx4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = gx4Var.d;
            if (str4 != null) {
                String str5 = swc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = gx4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: n67
            @Override // java.lang.Runnable
            public final void run() {
                s67.this.l(build);
            }
        });
    }

    @Override // ql
    public final void t(pl plVar, h67 h67Var) {
        qc7 qc7Var = plVar.d;
        if (qc7Var != null) {
            gx4 gx4Var = h67Var.c;
            gx4Var.getClass();
            int i = h67Var.d;
            lbc lbcVar = plVar.b;
            qc7Var.getClass();
            lr lrVar = new lr(gx4Var, i, this.c.d(lbcVar, qc7Var));
            int i2 = h67Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.K = lrVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.L = lrVar;
                    return;
                }
            }
            this.J = lrVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ql
    public final void v(pl plVar, int i) {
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
    /* JADX WARN: Type inference failed for: r9v16, types: [lr] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // ql
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(yd4 yd4Var, zl2 zl2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        gh9 gh9Var;
        gh9 gh9Var2;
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
        gx4 gx4Var;
        by3 by3Var;
        int i4;
        if (((ft4) zl2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((ft4) zl2Var.b).a.size(); i5++) {
            int a = ((ft4) zl2Var.b).a(i5);
            pl plVar = (pl) ((SparseArray) zl2Var.c).get(a);
            plVar.getClass();
            hi3 hi3Var = this.c;
            if (a == 0) {
                synchronized (hi3Var) {
                    hi3Var.d.getClass();
                    lbc lbcVar = hi3Var.e;
                    hi3Var.e = plVar.b;
                    Iterator it = hi3Var.c.values().iterator();
                    while (it.hasNext()) {
                        gi3 gi3Var = (gi3) it.next();
                        if (!gi3Var.b(lbcVar, hi3Var.e) || gi3Var.a(plVar)) {
                            it.remove();
                            if (gi3Var.a.equals(hi3Var.f)) {
                                hi3Var.a(gi3Var);
                            }
                            if (gi3Var.e) {
                                hi3Var.d.q(plVar, gi3Var.a);
                            }
                        }
                    }
                    hi3Var.e(plVar);
                }
            } else if (a == 11) {
                hi3Var.g(plVar, this.x);
            } else {
                hi3Var.f(plVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zl2Var.H(0)) {
            pl plVar2 = (pl) ((SparseArray) zl2Var.c).get(0);
            plVar2.getClass();
            if (this.w != null) {
                n(plVar2.b, plVar2.d);
            }
        }
        if (zl2Var.H(2) && this.w != null) {
            zv4 listIterator = yd4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    by3Var = null;
                    break;
                }
                slc slcVar = (slc) listIterator.next();
                for (int i6 = 0; i6 < slcVar.a; i6++) {
                    if (slcVar.e[i6] && (by3Var = slcVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (by3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = swc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= by3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = by3Var.a[i7].b;
                    if (uuid.equals(p81.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(p81.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(p81.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (zl2Var.H(1011)) {
            this.U++;
        }
        hd4 hd4Var = this.I;
        if (hd4Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = hd4Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                gh9Var = new gh9(20, 0, (byte) 1);
            } else {
                if (hd4Var instanceof hd4) {
                    z = hd4Var.d == 1;
                    i = hd4Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = hd4Var.getCause();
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
                            gh9Var = new gh9(35, 0, (byte) 1);
                        } else if (i == 3) {
                            gh9Var = new gh9(15, 0, (byte) 1);
                        } else if (i == 2) {
                            gh9Var = new gh9(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                        this.b.execute(new Runnable() { // from class: p67
                            @Override // java.lang.Runnable
                            public final void run() {
                                s67.this.h(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof a07) {
                        b6 = 13;
                        gh9Var2 = new gh9(13, swc.D(((a07) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof yz6) {
                            gh9Var = new gh9(14, ((yz6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            gh9Var = new gh9(14, 0, (byte) 1);
                        } else if (cause instanceof n60) {
                            gh9Var = new gh9(17, 0, (byte) 1);
                        } else if (cause instanceof q60) {
                            gh9Var2 = new gh9(18, ((q60) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (swc.C(errorCode)) {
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
                            gh9Var2 = new gh9(i9, errorCode, (byte) 1);
                        } else {
                            gh9Var = new gh9(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                        this.b.execute(new Runnable() { // from class: p67
                            @Override // java.lang.Runnable
                            public final void run() {
                                s67.this.h(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    gh9Var = gh9Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                    this.b.execute(new Runnable() { // from class: p67
                        @Override // java.lang.Runnable
                        public final void run() {
                            s67.this.h(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof uu5) {
                    gh9Var = new gh9(5, ((uu5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof tu5) || (cause instanceof be8)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        gh9Var = new gh9(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof su5;
                        if (z3 || (cause instanceof gsc)) {
                            b7 = 9;
                            if (u03.g(context).h() == 1) {
                                gh9Var = new gh9(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    gh9Var = new gh9(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        gh9Var = new gh9(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((su5) cause).b == 1) {
                                            gh9Var = new gh9(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            gh9Var = new gh9(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                                this.b.execute(new Runnable() { // from class: p67
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        s67.this.h(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            gh9Var = new gh9(21, 0, (byte) 1);
                        } else if (cause instanceof cy3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = swc.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (swc.C(D)) {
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
                                gh9Var = new gh9(i2, D, (byte) 1);
                            } else {
                                gh9Var = cause3 instanceof MediaDrmResetException ? new gh9(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new gh9(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new gh9(29, 0, (byte) 1) : cause3 instanceof huc ? new gh9(23, 0, (byte) 1) : cause3 instanceof gg3 ? new gh9(28, 0, (byte) 1) : new gh9(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof kj4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            gh9Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new gh9(32, 0, (byte) 1) : new gh9(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            gh9Var = new gh9(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                        this.b.execute(new Runnable() { // from class: p67
                            @Override // java.lang.Runnable
                            public final void run() {
                                s67.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
                    this.b.execute(new Runnable() { // from class: p67
                        @Override // java.lang.Runnable
                        public final void run() {
                            s67.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(gh9Var.b).setSubErrorCode(gh9Var.c).setException(hd4Var).build();
            this.b.execute(new Runnable() { // from class: p67
                @Override // java.lang.Runnable
                public final void run() {
                    s67.this.h(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (zl2Var.H(i3)) {
            tlc f0 = yd4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    gx4Var = null;
                } else {
                    gx4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        r(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, gx4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = gx4Var;
                    r(0, elapsedRealtime, gx4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, gx4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = gx4Var;
                    r(2, elapsedRealtime, gx4Var, i12);
                }
                r9 = gx4Var;
                if (b(this.J)) {
                    lr lrVar = this.J;
                    gx4 gx4Var2 = (gx4) lrVar.c;
                    if (gx4Var2.B != -1) {
                        int i13 = lrVar.b;
                        if (!Objects.equals(this.M, gx4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = gx4Var2;
                            r(1, elapsedRealtime, gx4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (b(this.K)) {
                    lr lrVar2 = this.K;
                    gx4 gx4Var3 = (gx4) lrVar2.c;
                    int i15 = lrVar2.b;
                    if (!Objects.equals(this.N, gx4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = gx4Var3;
                        r(0, elapsedRealtime, gx4Var3, i16);
                    }
                    this.K = r9;
                }
                if (b(this.L)) {
                    lr lrVar3 = this.L;
                    gx4 gx4Var4 = (gx4) lrVar3.c;
                    int i17 = lrVar3.b;
                    if (!Objects.equals(this.O, gx4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = gx4Var4;
                        r(2, elapsedRealtime, gx4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (u03.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: o67
                        @Override // java.lang.Runnable
                        public final void run() {
                            s67.this.g(build3);
                        }
                    });
                }
                if (yd4Var.h() != 2) {
                    this.P = false;
                }
                if (yd4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (zl2Var.H(10)) {
                        this.R = true;
                    }
                }
                int h = yd4Var.h();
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
                            } else if (yd4Var.s()) {
                                if (yd4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (yd4Var.s()) {
                                    if (yd4Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: r67
                        @Override // java.lang.Runnable
                        public final void run() {
                            s67.this.j(build4);
                        }
                    });
                }
                if (zl2Var.H(1028)) {
                    return;
                }
                hi3 hi3Var2 = this.c;
                pl plVar3 = (pl) ((SparseArray) zl2Var.c).get(1028);
                plVar3.getClass();
                hi3Var2.b(plVar3);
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
        switch (u03.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (yd4Var.h() != 2) {
        }
        if (yd4Var.U() != null) {
        }
        int h2 = yd4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (zl2Var.H(1028)) {
        }
    }

    @Override // ql
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override // ql
    public final void onSeekStarted(pl plVar) {
    }
}
