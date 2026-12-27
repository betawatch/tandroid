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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m67 implements ol {
    public bd4 I;
    public jr J;
    public jr K;
    public jr L;
    public bx4 M;
    public bx4 N;
    public bx4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final zh3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ig0.a();
    public final mud f = new mud();
    public final kud h = new kud();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public m67(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        zh3 zh3Var = new zh3();
        this.c = zh3Var;
        zh3Var.d = this;
    }

    public static m67 c(Context context) {
        MediaMetricsManager g = no6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new m67(context, g.createPlaybackSession());
    }

    @Override // ol
    public final void a(b67 b67Var) {
        this.Q = b67Var.a;
    }

    public final boolean b(jr jrVar) {
        String str;
        if (jrVar == null) {
            return false;
        }
        String str2 = (String) jrVar.d;
        zh3 zh3Var = this.c;
        synchronized (zh3Var) {
            str = zh3Var.f;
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
            this.b.execute(new Runnable() { // from class: k67
                @Override // java.lang.Runnable
                public final void run() {
                    m67.this.f(build);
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
    public final void i(pe3 pe3Var) {
        this.S += pe3Var.g;
        this.T += pe3Var.e;
    }

    @Override // ol
    public final void j(nl nlVar, int i, long j) {
        jc7 jc7Var = nlVar.d;
        if (jc7Var != null) {
            String d = this.c.d(nlVar.b, jc7Var);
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
    public final void m(cle cleVar) {
        jr jrVar = this.J;
        if (jrVar != null) {
            bx4 bx4Var = (bx4) jrVar.c;
            if (bx4Var.B == -1) {
                ax4 a = bx4Var.a();
                a.z = cleVar.a;
                a.A = cleVar.b;
                this.J = new jr(new bx4(a), jrVar.b, (String) jrVar.d);
            }
        }
    }

    public final void n(nud nudVar, jc7 jc7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (jc7Var == null || (b = nudVar.b(jc7Var.a)) == -1) {
            return;
        }
        kud kudVar = this.h;
        int i = 0;
        nudVar.f(b, kudVar, false);
        int i2 = kudVar.c;
        mud mudVar = this.f;
        nudVar.n(i2, mudVar);
        s57 s57Var = mudVar.b.b;
        if (s57Var != null) {
            int O = ufe.O(s57Var.a, s57Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (mudVar.l != -9223372036854775807L && !mudVar.j && !mudVar.h && !mudVar.a()) {
            builder.setMediaDurationMillis(ufe.n0(mudVar.l));
        }
        builder.setPlaybackType(mudVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // ol
    public final void o(bd4 bd4Var) {
        this.I = bd4Var;
    }

    public final void p(nl nlVar, String str) {
        jc7 jc7Var = nlVar.d;
        if (jc7Var == null || !jc7Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            n(nlVar.b, jc7Var);
        }
    }

    public final void q(nl nlVar, String str) {
        jc7 jc7Var = nlVar.d;
        if ((jc7Var == null || !jc7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, bx4 bx4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (bx4Var != null) {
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
            String str = bx4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = bx4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = bx4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = bx4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = bx4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = bx4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = bx4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = bx4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = bx4Var.d;
            if (str4 != null) {
                String str5 = ufe.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = bx4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: h67
            @Override // java.lang.Runnable
            public final void run() {
                m67.this.l(build);
            }
        });
    }

    @Override // ol
    public final void t(nl nlVar, b67 b67Var) {
        jc7 jc7Var = nlVar.d;
        if (jc7Var != null) {
            bx4 bx4Var = b67Var.c;
            bx4Var.getClass();
            int i = b67Var.d;
            nud nudVar = nlVar.b;
            jc7Var.getClass();
            jr jrVar = new jr(bx4Var, i, this.c.d(nudVar, jc7Var));
            int i2 = b67Var.b;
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
    public final void x(sd4 sd4Var, rl2 rl2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        bh9 bh9Var;
        bh9 bh9Var2;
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
        bx4 bx4Var;
        wx3 wx3Var;
        int i4;
        if (((zs4) rl2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((zs4) rl2Var.b).a.size(); i5++) {
            int a = ((zs4) rl2Var.b).a(i5);
            nl nlVar = (nl) ((SparseArray) rl2Var.c).get(a);
            nlVar.getClass();
            zh3 zh3Var = this.c;
            if (a == 0) {
                synchronized (zh3Var) {
                    zh3Var.d.getClass();
                    nud nudVar = zh3Var.e;
                    zh3Var.e = nlVar.b;
                    Iterator it = zh3Var.c.values().iterator();
                    while (it.hasNext()) {
                        yh3 yh3Var = (yh3) it.next();
                        if (!yh3Var.b(nudVar, zh3Var.e) || yh3Var.a(nlVar)) {
                            it.remove();
                            if (yh3Var.a.equals(zh3Var.f)) {
                                zh3Var.a(yh3Var);
                            }
                            if (yh3Var.e) {
                                zh3Var.d.q(nlVar, yh3Var.a);
                            }
                        }
                    }
                    zh3Var.e(nlVar);
                }
            } else if (a == 11) {
                zh3Var.g(nlVar, this.x);
            } else {
                zh3Var.f(nlVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (rl2Var.O(0)) {
            nl nlVar2 = (nl) ((SparseArray) rl2Var.c).get(0);
            nlVar2.getClass();
            if (this.w != null) {
                n(nlVar2.b, nlVar2.d);
            }
        }
        if (rl2Var.O(2) && this.w != null) {
            uv4 listIterator = sd4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    wx3Var = null;
                    break;
                }
                t4e t4eVar = (t4e) listIterator.next();
                for (int i6 = 0; i6 < t4eVar.a; i6++) {
                    if (t4eVar.e[i6] && (wx3Var = t4eVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (wx3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = ufe.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= wx3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = wx3Var.a[i7].b;
                    if (uuid.equals(k81.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(k81.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(k81.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (rl2Var.O(1011)) {
            this.U++;
        }
        bd4 bd4Var = this.I;
        if (bd4Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = bd4Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                bh9Var = new bh9(20, 0, (byte) 1);
            } else {
                if (bd4Var instanceof bd4) {
                    z = bd4Var.d == 1;
                    i = bd4Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = bd4Var.getCause();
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
                            bh9Var = new bh9(35, 0, (byte) 1);
                        } else if (i == 3) {
                            bh9Var = new bh9(15, 0, (byte) 1);
                        } else if (i == 2) {
                            bh9Var = new bh9(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                        this.b.execute(new Runnable() { // from class: j67
                            @Override // java.lang.Runnable
                            public final void run() {
                                m67.this.h(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof tz6) {
                        b6 = 13;
                        bh9Var2 = new bh9(13, ufe.D(((tz6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof rz6) {
                            bh9Var = new bh9(14, ((rz6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            bh9Var = new bh9(14, 0, (byte) 1);
                        } else if (cause instanceof l60) {
                            bh9Var = new bh9(17, 0, (byte) 1);
                        } else if (cause instanceof o60) {
                            bh9Var2 = new bh9(18, ((o60) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (ufe.C(errorCode)) {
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
                            bh9Var2 = new bh9(i9, errorCode, (byte) 1);
                        } else {
                            bh9Var = new bh9(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                        this.b.execute(new Runnable() { // from class: j67
                            @Override // java.lang.Runnable
                            public final void run() {
                                m67.this.h(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    bh9Var = bh9Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                    this.b.execute(new Runnable() { // from class: j67
                        @Override // java.lang.Runnable
                        public final void run() {
                            m67.this.h(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof nu5) {
                    bh9Var = new bh9(5, ((nu5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof mu5) || (cause instanceof wd8)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        bh9Var = new bh9(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof lu5;
                        if (z3 || (cause instanceof hbe)) {
                            b7 = 9;
                            if (n03.g(context).h() == 1) {
                                bh9Var = new bh9(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    bh9Var = new bh9(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        bh9Var = new bh9(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((lu5) cause).b == 1) {
                                            bh9Var = new bh9(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            bh9Var = new bh9(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                                this.b.execute(new Runnable() { // from class: j67
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        m67.this.h(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            bh9Var = new bh9(21, 0, (byte) 1);
                        } else if (cause instanceof xx3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = ufe.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (ufe.C(D)) {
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
                                bh9Var = new bh9(i2, D, (byte) 1);
                            } else {
                                bh9Var = cause3 instanceof MediaDrmResetException ? new bh9(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new bh9(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new bh9(29, 0, (byte) 1) : cause3 instanceof jde ? new bh9(23, 0, (byte) 1) : cause3 instanceof zf3 ? new bh9(28, 0, (byte) 1) : new bh9(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof ej4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            bh9Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new bh9(32, 0, (byte) 1) : new bh9(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            bh9Var = new bh9(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                        this.b.execute(new Runnable() { // from class: j67
                            @Override // java.lang.Runnable
                            public final void run() {
                                m67.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
                    this.b.execute(new Runnable() { // from class: j67
                        @Override // java.lang.Runnable
                        public final void run() {
                            m67.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(bh9Var.b).setSubErrorCode(bh9Var.c).setException(bd4Var).build();
            this.b.execute(new Runnable() { // from class: j67
                @Override // java.lang.Runnable
                public final void run() {
                    m67.this.h(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (rl2Var.O(i3)) {
            u4e f0 = sd4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    bx4Var = null;
                } else {
                    bx4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        r(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, bx4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = bx4Var;
                    r(0, elapsedRealtime, bx4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, bx4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = bx4Var;
                    r(2, elapsedRealtime, bx4Var, i12);
                }
                r9 = bx4Var;
                if (b(this.J)) {
                    jr jrVar = this.J;
                    bx4 bx4Var2 = (bx4) jrVar.c;
                    if (bx4Var2.B != -1) {
                        int i13 = jrVar.b;
                        if (!Objects.equals(this.M, bx4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = bx4Var2;
                            r(1, elapsedRealtime, bx4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (b(this.K)) {
                    jr jrVar2 = this.K;
                    bx4 bx4Var3 = (bx4) jrVar2.c;
                    int i15 = jrVar2.b;
                    if (!Objects.equals(this.N, bx4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = bx4Var3;
                        r(0, elapsedRealtime, bx4Var3, i16);
                    }
                    this.K = r9;
                }
                if (b(this.L)) {
                    jr jrVar3 = this.L;
                    bx4 bx4Var4 = (bx4) jrVar3.c;
                    int i17 = jrVar3.b;
                    if (!Objects.equals(this.O, bx4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = bx4Var4;
                        r(2, elapsedRealtime, bx4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (n03.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: i67
                        @Override // java.lang.Runnable
                        public final void run() {
                            m67.this.g(build3);
                        }
                    });
                }
                if (sd4Var.h() != 2) {
                    this.P = false;
                }
                if (sd4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (rl2Var.O(10)) {
                        this.R = true;
                    }
                }
                int h = sd4Var.h();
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
                            } else if (sd4Var.s()) {
                                if (sd4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (sd4Var.s()) {
                                    if (sd4Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: l67
                        @Override // java.lang.Runnable
                        public final void run() {
                            m67.this.k(build4);
                        }
                    });
                }
                if (rl2Var.O(1028)) {
                    return;
                }
                zh3 zh3Var2 = this.c;
                nl nlVar3 = (nl) ((SparseArray) rl2Var.c).get(1028);
                nlVar3.getClass();
                zh3Var2.b(nlVar3);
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
        switch (n03.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (sd4Var.h() != 2) {
        }
        if (sd4Var.U() != null) {
        }
        int h2 = sd4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (rl2Var.O(1028)) {
        }
    }

    @Override // ol
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ol
    public final void onSeekStarted(nl nlVar) {
    }
}
