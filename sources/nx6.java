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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nx6 implements dl {
    public n74 I;
    public yq J;
    public yq K;
    public yq L;
    public qq4 M;
    public qq4 N;
    public qq4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final pd3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = jf0.a();
    public final yye f = new yye();
    public final wye h = new wye();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public nx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        pd3 pd3Var = new pd3();
        this.c = pd3Var;
        pd3Var.d = this;
    }

    public static nx6 e(Context context) {
        MediaMetricsManager g = qf6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new nx6(context, g.createPlaybackSession());
    }

    @Override // dl
    public final void a(ax6 ax6Var) {
        this.Q = ax6Var.a;
    }

    @Override // dl
    public final void b(fa3 fa3Var) {
        this.S += fa3Var.g;
        this.T += fa3Var.e;
    }

    @Override // dl
    public final void c(cl clVar, int i, long j) {
        k37 k37Var = clVar.d;
        if (k37Var != null) {
            String d = this.c.d(clVar.b, k37Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final boolean d(yq yqVar) {
        String str;
        if (yqVar == null) {
            return false;
        }
        String str2 = (String) yqVar.d;
        pd3 pd3Var = this.c;
        synchronized (pd3Var) {
            str = pd3Var.f;
        }
        return str2.equals(str);
    }

    public final void f() {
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
            this.b.execute(new Runnable() { // from class: lx6
                @Override // java.lang.Runnable
                public final void run() {
                    nx6.this.h(build);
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

    public final LogSessionId g() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void h(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void i(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void j(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void k(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(zye zyeVar, k37 k37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (k37Var == null || (b = zyeVar.b(k37Var.a)) == -1) {
            return;
        }
        wye wyeVar = this.h;
        int i = 0;
        zyeVar.f(b, wyeVar, false);
        int i2 = wyeVar.c;
        yye yyeVar = this.f;
        zyeVar.n(i2, yyeVar);
        sw6 sw6Var = yyeVar.b.b;
        if (sw6Var != null) {
            int O = pjf.O(sw6Var.a, sw6Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (yyeVar.l != -9223372036854775807L && !yyeVar.j && !yyeVar.h && !yyeVar.a()) {
            builder.setMediaDurationMillis(pjf.n0(yyeVar.l));
        }
        builder.setPlaybackType(yyeVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // dl
    public final void n(dpf dpfVar) {
        yq yqVar = this.J;
        if (yqVar != null) {
            qq4 qq4Var = (qq4) yqVar.c;
            if (qq4Var.B == -1) {
                pq4 a = qq4Var.a();
                a.z = dpfVar.a;
                a.A = dpfVar.b;
                this.J = new yq(new qq4(a), yqVar.b, (String) yqVar.d);
            }
        }
    }

    public final void o(cl clVar, String str) {
        k37 k37Var = clVar.d;
        if (k37Var == null || !k37Var.c()) {
            f();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(clVar.b, k37Var);
        }
    }

    public final void p(cl clVar, String str) {
        k37 k37Var = clVar.d;
        if ((k37Var == null || !k37Var.c()) && str.equals(this.s)) {
            f();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, qq4 qq4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (qq4Var != null) {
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
            String str = qq4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = qq4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = qq4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = qq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = qq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = qq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = qq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = qq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = qq4Var.d;
            if (str4 != null) {
                String str5 = pjf.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = qq4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: ix6
            @Override // java.lang.Runnable
            public final void run() {
                nx6.this.l(build);
            }
        });
    }

    @Override // dl
    public final void s(n74 n74Var) {
        this.I = n74Var;
    }

    @Override // dl
    public final void u(cl clVar, ax6 ax6Var) {
        k37 k37Var = clVar.d;
        if (k37Var != null) {
            qq4 qq4Var = ax6Var.c;
            qq4Var.getClass();
            int i = ax6Var.d;
            zye zyeVar = clVar.b;
            k37Var.getClass();
            yq yqVar = new yq(qq4Var, i, this.c.d(zyeVar, k37Var));
            int i2 = ax6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.K = yqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.L = yqVar;
                    return;
                }
            }
            this.J = yqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dl
    public final void w(cl clVar, int i) {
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
    /* JADX WARN: Type inference failed for: r9v16, types: [yq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // dl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(e84 e84Var, uh2 uh2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        n59 n59Var;
        n59 n59Var2;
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
        qq4 qq4Var;
        ht3 ht3Var;
        int i4;
        if (((rm4) uh2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((rm4) uh2Var.b).a.size(); i5++) {
            int a = ((rm4) uh2Var.b).a(i5);
            cl clVar = (cl) ((SparseArray) uh2Var.c).get(a);
            clVar.getClass();
            pd3 pd3Var = this.c;
            if (a == 0) {
                synchronized (pd3Var) {
                    pd3Var.d.getClass();
                    zye zyeVar = pd3Var.e;
                    pd3Var.e = clVar.b;
                    Iterator it = pd3Var.c.values().iterator();
                    while (it.hasNext()) {
                        od3 od3Var = (od3) it.next();
                        if (!od3Var.b(zyeVar, pd3Var.e) || od3Var.a(clVar)) {
                            it.remove();
                            if (od3Var.a.equals(pd3Var.f)) {
                                pd3Var.a(od3Var);
                            }
                            if (od3Var.e) {
                                pd3Var.d.p(clVar, od3Var.a);
                            }
                        }
                    }
                    pd3Var.e(clVar);
                }
            } else if (a == 11) {
                pd3Var.g(clVar, this.x);
            } else {
                pd3Var.f(clVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uh2Var.X(0)) {
            cl clVar2 = (cl) ((SparseArray) uh2Var.c).get(0);
            clVar2.getClass();
            if (this.w != null) {
                m(clVar2.b, clVar2.d);
            }
        }
        if (uh2Var.X(2) && this.w != null) {
            mp4 listIterator = e84Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    ht3Var = null;
                    break;
                }
                s8f s8fVar = (s8f) listIterator.next();
                for (int i6 = 0; i6 < s8fVar.a; i6++) {
                    if (s8fVar.e[i6] && (ht3Var = s8fVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (ht3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = pjf.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= ht3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = ht3Var.a[i7].b;
                    if (uuid.equals(w61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(w61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(w61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (uh2Var.X(1011)) {
            this.U++;
        }
        n74 n74Var = this.I;
        if (n74Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = n74Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                n59Var = new n59(20, 0, (byte) 1);
            } else {
                if (n74Var instanceof n74) {
                    z = n74Var.d == 1;
                    i = n74Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = n74Var.getCause();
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
                            n59Var = new n59(35, 0, (byte) 1);
                        } else if (i == 3) {
                            n59Var = new n59(15, 0, (byte) 1);
                        } else if (i == 2) {
                            n59Var = new n59(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                        this.b.execute(new Runnable() { // from class: kx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                nx6.this.j(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof tq6) {
                        b6 = 13;
                        n59Var2 = new n59(13, pjf.D(((tq6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof rq6) {
                            n59Var = new n59(14, ((rq6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            n59Var = new n59(14, 0, (byte) 1);
                        } else if (cause instanceof r50) {
                            n59Var = new n59(17, 0, (byte) 1);
                        } else if (cause instanceof u50) {
                            n59Var2 = new n59(18, ((u50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (pjf.C(errorCode)) {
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
                            n59Var2 = new n59(i9, errorCode, (byte) 1);
                        } else {
                            n59Var = new n59(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                        this.b.execute(new Runnable() { // from class: kx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                nx6.this.j(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    n59Var = n59Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                    this.b.execute(new Runnable() { // from class: kx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            nx6.this.j(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof yl5) {
                    n59Var = new n59(5, ((yl5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof xl5) || (cause instanceof k48)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        n59Var = new n59(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof wl5;
                        if (z3 || (cause instanceof iff)) {
                            b7 = 9;
                            if (hw2.g(context).h() == 1) {
                                n59Var = new n59(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    n59Var = new n59(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        n59Var = new n59(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((wl5) cause).b == 1) {
                                            n59Var = new n59(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            n59Var = new n59(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                                this.b.execute(new Runnable() { // from class: kx6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        nx6.this.j(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            n59Var = new n59(21, 0, (byte) 1);
                        } else if (cause instanceof it3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = pjf.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (pjf.C(D)) {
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
                                n59Var = new n59(i2, D, (byte) 1);
                            } else {
                                n59Var = cause3 instanceof MediaDrmResetException ? new n59(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new n59(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new n59(29, 0, (byte) 1) : cause3 instanceof hhf ? new n59(23, 0, (byte) 1) : cause3 instanceof pb3 ? new n59(28, 0, (byte) 1) : new n59(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof kd4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            n59Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new n59(32, 0, (byte) 1) : new n59(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            n59Var = new n59(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                        this.b.execute(new Runnable() { // from class: kx6
                            @Override // java.lang.Runnable
                            public final void run() {
                                nx6.this.j(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
                    this.b.execute(new Runnable() { // from class: kx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            nx6.this.j(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(n59Var.b).setSubErrorCode(n59Var.c).setException(n74Var).build();
            this.b.execute(new Runnable() { // from class: kx6
                @Override // java.lang.Runnable
                public final void run() {
                    nx6.this.j(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (uh2Var.X(i3)) {
            t8f f0 = e84Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    qq4Var = null;
                } else {
                    qq4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, qq4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = qq4Var;
                    q(0, elapsedRealtime, qq4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, qq4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = qq4Var;
                    q(2, elapsedRealtime, qq4Var, i12);
                }
                r9 = qq4Var;
                if (d(this.J)) {
                    yq yqVar = this.J;
                    qq4 qq4Var2 = (qq4) yqVar.c;
                    if (qq4Var2.B != -1) {
                        int i13 = yqVar.b;
                        if (!Objects.equals(this.M, qq4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = qq4Var2;
                            q(1, elapsedRealtime, qq4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (d(this.K)) {
                    yq yqVar2 = this.K;
                    qq4 qq4Var3 = (qq4) yqVar2.c;
                    int i15 = yqVar2.b;
                    if (!Objects.equals(this.N, qq4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = qq4Var3;
                        q(0, elapsedRealtime, qq4Var3, i16);
                    }
                    this.K = r9;
                }
                if (d(this.L)) {
                    yq yqVar3 = this.L;
                    qq4 qq4Var4 = (qq4) yqVar3.c;
                    int i17 = yqVar3.b;
                    if (!Objects.equals(this.O, qq4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = qq4Var4;
                        q(2, elapsedRealtime, qq4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (hw2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: jx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            nx6.this.i(build3);
                        }
                    });
                }
                if (e84Var.h() != 2) {
                    this.P = false;
                }
                if (e84Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (uh2Var.X(10)) {
                        this.R = true;
                    }
                }
                int h = e84Var.h();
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
                            } else if (e84Var.s()) {
                                if (e84Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (e84Var.s()) {
                                    if (e84Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: mx6
                        @Override // java.lang.Runnable
                        public final void run() {
                            nx6.this.k(build4);
                        }
                    });
                }
                if (uh2Var.X(1028)) {
                    return;
                }
                pd3 pd3Var2 = this.c;
                cl clVar3 = (cl) ((SparseArray) uh2Var.c).get(1028);
                clVar3.getClass();
                pd3Var2.b(clVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (d(this.J)) {
        }
        if (d(this.K)) {
        }
        if (d(this.L)) {
        }
        switch (hw2.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (e84Var.h() != 2) {
        }
        if (e84Var.U() != null) {
        }
        int h2 = e84Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (uh2Var.X(1028)) {
        }
    }

    @Override // dl
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override // dl
    public final void onSeekStarted(cl clVar) {
    }
}
