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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fv6 implements dl {
    public v54 I;
    public yq J;
    public yq K;
    public yq L;
    public wo4 M;
    public wo4 N;
    public wo4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final lc3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = if0.a();
    public final cze f = new cze();
    public final aze h = new aze();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public fv6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        lc3 lc3Var = new lc3();
        this.c = lc3Var;
        lc3Var.d = this;
    }

    public static fv6 g(Context context) {
        MediaMetricsManager g = ld6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new fv6(context, g.createPlaybackSession());
    }

    @Override // dl
    public final void a(tu6 tu6Var) {
        this.Q = tu6Var.a;
    }

    @Override // dl
    public final void b(a93 a93Var) {
        this.S += a93Var.g;
        this.T += a93Var.e;
    }

    @Override // dl
    public final void c(cl clVar, int i, long j) {
        c17 c17Var = clVar.d;
        if (c17Var != null) {
            String d = this.c.d(clVar.b, c17Var);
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
        lc3 lc3Var = this.c;
        synchronized (lc3Var) {
            str = lc3Var.f;
        }
        return str2.equals(str);
    }

    @Override // dl
    public final void e(bpf bpfVar) {
        yq yqVar = this.J;
        if (yqVar != null) {
            wo4 wo4Var = (wo4) yqVar.c;
            if (wo4Var.B == -1) {
                vo4 a = wo4Var.a();
                a.z = bpfVar.a;
                a.A = bpfVar.b;
                this.J = new yq(new wo4(a), yqVar.b, (String) yqVar.d);
            }
        }
    }

    @Override // dl
    public final void f(v54 v54Var) {
        this.I = v54Var;
    }

    public final void h() {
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
            this.b.execute(new Runnable() { // from class: dv6
                @Override // java.lang.Runnable
                public final void run() {
                    fv6.this.j(build);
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

    public final LogSessionId i() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void j(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void k(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void l(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void m(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void n(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void o(dze dzeVar, c17 c17Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (c17Var == null || (b = dzeVar.b(c17Var.a)) == -1) {
            return;
        }
        aze azeVar = this.h;
        int i = 0;
        dzeVar.f(b, azeVar, false);
        int i2 = azeVar.c;
        cze czeVar = this.f;
        dzeVar.n(i2, czeVar);
        ku6 ku6Var = czeVar.b.b;
        if (ku6Var != null) {
            int O = ojf.O(ku6Var.a, ku6Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (czeVar.l != -9223372036854775807L && !czeVar.j && !czeVar.h && !czeVar.a()) {
            builder.setMediaDurationMillis(ojf.n0(czeVar.l));
        }
        builder.setPlaybackType(czeVar.a() ? 2 : 1);
        this.V = true;
    }

    public final void p(cl clVar, String str) {
        c17 c17Var = clVar.d;
        if (c17Var == null || !c17Var.c()) {
            h();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            o(clVar.b, c17Var);
        }
    }

    public final void q(cl clVar, String str) {
        c17 c17Var = clVar.d;
        if ((c17Var == null || !c17Var.c()) && str.equals(this.s)) {
            h();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, wo4 wo4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (wo4Var != null) {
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
            String str = wo4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = wo4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = wo4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = wo4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = wo4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = wo4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = wo4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = wo4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = wo4Var.d;
            if (str4 != null) {
                String str5 = ojf.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = wo4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: av6
            @Override // java.lang.Runnable
            public final void run() {
                fv6.this.n(build);
            }
        });
    }

    @Override // dl
    public final void u(cl clVar, tu6 tu6Var) {
        c17 c17Var = clVar.d;
        if (c17Var != null) {
            wo4 wo4Var = tu6Var.c;
            wo4Var.getClass();
            int i = tu6Var.d;
            dze dzeVar = clVar.b;
            c17Var.getClass();
            yq yqVar = new yq(wo4Var, i, this.c.d(dzeVar, c17Var));
            int i2 = tu6Var.b;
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
    /* JADX WARN: Removed duplicated region for block: B:127:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ef  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [yq] */
    /* JADX WARN: Type inference failed for: r10v18 */
    @Override // dl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(m64 m64Var, yg2 yg2Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        a29 a29Var;
        a29 a29Var2;
        byte b7;
        byte b8;
        byte b9;
        byte b10;
        int i2;
        int i3;
        byte b11;
        ?? r10;
        byte b12;
        byte b13;
        boolean z2;
        wo4 wo4Var;
        xr3 xr3Var;
        int i4;
        if (((xk4) yg2Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((xk4) yg2Var.b).a.size(); i5++) {
            int a = ((xk4) yg2Var.b).a(i5);
            cl clVar = (cl) ((SparseArray) yg2Var.c).get(a);
            clVar.getClass();
            lc3 lc3Var = this.c;
            if (a == 0) {
                synchronized (lc3Var) {
                    lc3Var.d.getClass();
                    dze dzeVar = lc3Var.e;
                    lc3Var.e = clVar.b;
                    Iterator it = lc3Var.c.values().iterator();
                    while (it.hasNext()) {
                        kc3 kc3Var = (kc3) it.next();
                        if (!kc3Var.b(dzeVar, lc3Var.e) || kc3Var.a(clVar)) {
                            it.remove();
                            if (kc3Var.a.equals(lc3Var.f)) {
                                lc3Var.a(kc3Var);
                            }
                            if (kc3Var.e) {
                                lc3Var.d.q(clVar, kc3Var.a);
                            }
                        }
                    }
                    lc3Var.e(clVar);
                }
            } else if (a == 11) {
                lc3Var.g(clVar, this.x);
            } else {
                lc3Var.f(clVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (yg2Var.h(0)) {
            cl clVar2 = (cl) ((SparseArray) yg2Var.c).get(0);
            clVar2.getClass();
            if (this.w != null) {
                o(clVar2.b, clVar2.d);
            }
        }
        if (yg2Var.h(2) && this.w != null) {
            sn4 listIterator = m64Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    xr3Var = null;
                    break;
                }
                v8f v8fVar = (v8f) listIterator.next();
                for (int i6 = 0; i6 < v8fVar.a; i6++) {
                    if (v8fVar.e[i6] && (xr3Var = v8fVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (xr3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = ojf.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= xr3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = xr3Var.a[i7].b;
                    if (uuid.equals(q61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(q61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(q61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (yg2Var.h(1011)) {
            this.U++;
        }
        v54 v54Var = this.I;
        if (v54Var == null) {
            b4 = 4;
            i3 = 1;
            b6 = 13;
            b = 6;
            b2 = 8;
            b3 = 7;
            b5 = 9;
        } else {
            int i8 = v54Var.a;
            Context context = this.a;
            boolean z3 = this.Q == 4;
            if (i8 == 1001) {
                a29Var = new a29(20, 0, (byte) 2);
            } else {
                if (v54Var instanceof v54) {
                    z = v54Var.d == 1;
                    i = v54Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = v54Var.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    int i9 = 28;
                    b = 6;
                    b2 = 8;
                    b3 = 7;
                    b4 = 4;
                    b5 = 9;
                    if (z) {
                        if (i == 0 || i == 1) {
                            a29Var = new a29(35, 0, (byte) 2);
                        } else if (i == 3) {
                            a29Var = new a29(15, 0, (byte) 2);
                        } else if (i == 2) {
                            a29Var = new a29(23, 0, (byte) 2);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                        this.b.execute(new Runnable() { // from class: cv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                fv6.this.l(build);
                            }
                        });
                        i3 = 1;
                        this.V = true;
                        this.I = null;
                    }
                    if (cause instanceof no6) {
                        b6 = 13;
                        a29Var2 = new a29(13, ojf.D(((no6) cause).d), (byte) 2);
                    } else {
                        b6 = 13;
                        if (cause instanceof lo6) {
                            a29Var2 = new a29(14, ((lo6) cause).a, (byte) 2);
                        } else {
                            if (cause instanceof OutOfMemoryError) {
                                a29Var = new a29(14, 0, (byte) 2);
                            } else if (cause instanceof q50) {
                                a29Var = new a29(17, 0, (byte) 2);
                            } else if (cause instanceof t50) {
                                a29Var2 = new a29(18, ((t50) cause).a, (byte) 2);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (ojf.C(errorCode)) {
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
                                a29Var2 = new a29(i9, errorCode, (byte) 2);
                            } else {
                                a29Var = new a29(22, 0, (byte) 2);
                            }
                            final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                            this.b.execute(new Runnable() { // from class: cv6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fv6.this.l(build2);
                                }
                            });
                            i3 = 1;
                            this.V = true;
                            this.I = null;
                        }
                    }
                    a29Var = a29Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                    this.b.execute(new Runnable() { // from class: cv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            fv6.this.l(build22);
                        }
                    });
                    i3 = 1;
                    this.V = true;
                    this.I = null;
                } else if (cause instanceof ak5) {
                    a29Var = new a29(5, ((ak5) cause).c, (byte) 2);
                } else {
                    if ((cause instanceof zj5) || (cause instanceof u18)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 4;
                        b10 = 8;
                        b = 6;
                        a29Var = new a29(z3 ? 10 : 11, 0, (byte) 2);
                    } else {
                        boolean z4 = cause instanceof yj5;
                        if (z4 || (cause instanceof hff)) {
                            b7 = 9;
                            if (jv2.g(context).h() == 1) {
                                a29Var = new a29(3, 0, (byte) 2);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    b = 6;
                                    a29Var = new a29(6, 0, (byte) 2);
                                    b5 = 9;
                                    b6 = 13;
                                    b2 = 8;
                                    b3 = 7;
                                    b4 = 4;
                                    final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                                    this.b.execute(new Runnable() { // from class: cv6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            fv6.this.l(build222);
                                        }
                                    });
                                    i3 = 1;
                                    this.V = true;
                                    this.I = null;
                                } else {
                                    b = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        a29Var = new a29(7, 0, (byte) 2);
                                        b5 = 9;
                                        b3 = 7;
                                        b6 = 13;
                                        b2 = 8;
                                        b4 = 4;
                                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                                        this.b.execute(new Runnable() { // from class: cv6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                fv6.this.l(build2222);
                                            }
                                        });
                                        i3 = 1;
                                        this.V = true;
                                        this.I = null;
                                    } else {
                                        b8 = 7;
                                        if (z4 && ((yj5) cause).b == 1) {
                                            a29Var = new a29(4, 0, (byte) 2);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 4;
                                            b6 = 13;
                                            b2 = 8;
                                            final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                                            this.b.execute(new Runnable() { // from class: cv6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    fv6.this.l(build22222);
                                                }
                                            });
                                            i3 = 1;
                                            this.V = true;
                                            this.I = null;
                                        } else {
                                            b9 = 4;
                                            b10 = 8;
                                            a29Var = new a29(8, 0, (byte) 2);
                                        }
                                    }
                                }
                            }
                        } else if (i8 == 1002) {
                            a29Var = new a29(21, 0, (byte) 2);
                        } else if (cause instanceof yr3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = ojf.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (ojf.C(D)) {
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
                                a29Var = new a29(i2, D, (byte) 2);
                            } else {
                                a29Var = cause3 instanceof MediaDrmResetException ? new a29(27, 0, (byte) 2) : cause3 instanceof NotProvisionedException ? new a29(24, 0, (byte) 2) : cause3 instanceof DeniedByServerException ? new a29(29, 0, (byte) 2) : cause3 instanceof ghf ? new a29(23, 0, (byte) 2) : cause3 instanceof ka3 ? new a29(28, 0, (byte) 2) : new a29(30, 0, (byte) 2);
                            }
                        } else if ((cause instanceof rb4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            a29Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new a29(32, 0, (byte) 2) : new a29(31, 0, (byte) 2);
                        } else {
                            b7 = 9;
                            a29Var = new a29(9, 0, (byte) 2);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 6;
                        b2 = 8;
                        b3 = 7;
                        b4 = 4;
                        final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                        this.b.execute(new Runnable() { // from class: cv6
                            @Override // java.lang.Runnable
                            public final void run() {
                                fv6.this.l(build222222);
                            }
                        });
                        i3 = 1;
                        this.V = true;
                        this.I = null;
                    }
                    b5 = b7;
                    b3 = b8;
                    b4 = b9;
                    b2 = b10;
                    b6 = 13;
                    final PlaybackErrorEvent build2222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
                    this.b.execute(new Runnable() { // from class: cv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            fv6.this.l(build2222222);
                        }
                    });
                    i3 = 1;
                    this.V = true;
                    this.I = null;
                }
            }
            b6 = 13;
            b = 6;
            b2 = 8;
            b3 = 7;
            b4 = 4;
            b5 = 9;
            final PlaybackErrorEvent build22222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(a29Var.b).setSubErrorCode(a29Var.c).setException(v54Var).build();
            this.b.execute(new Runnable() { // from class: cv6
                @Override // java.lang.Runnable
                public final void run() {
                    fv6.this.l(build22222222);
                }
            });
            i3 = 1;
            this.V = true;
            this.I = null;
        }
        if (yg2Var.h(2)) {
            w8f f0 = m64Var.f0();
            boolean a2 = f0.a(2);
            boolean a3 = f0.a(i3);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b11 = b4;
                    wo4Var = null;
                } else {
                    wo4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b11 = b4;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b11 = b4;
                        r(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, wo4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = wo4Var;
                    r(0, elapsedRealtime, wo4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, wo4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = wo4Var;
                    r(2, elapsedRealtime, wo4Var, i12);
                }
                r10 = wo4Var;
                if (d(this.J)) {
                    yq yqVar = this.J;
                    wo4 wo4Var2 = (wo4) yqVar.c;
                    if (wo4Var2.B != -1) {
                        int i13 = yqVar.b;
                        if (!Objects.equals(this.M, wo4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = wo4Var2;
                            r(1, elapsedRealtime, wo4Var2, i14);
                        }
                        this.J = r10;
                    }
                }
                if (d(this.K)) {
                    yq yqVar2 = this.K;
                    wo4 wo4Var3 = (wo4) yqVar2.c;
                    int i15 = yqVar2.b;
                    if (!Objects.equals(this.N, wo4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = wo4Var3;
                        r(0, elapsedRealtime, wo4Var3, i16);
                    }
                    this.K = r10;
                }
                if (d(this.L)) {
                    yq yqVar3 = this.L;
                    wo4 wo4Var4 = (wo4) yqVar3.c;
                    int i17 = yqVar3.b;
                    if (!Objects.equals(this.O, wo4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = wo4Var4;
                        r(2, elapsedRealtime, wo4Var4, i18);
                    }
                    this.L = r10;
                }
                switch (jv2.g(this.a).h()) {
                    case 0:
                        b12 = 0;
                        break;
                    case 1:
                        b12 = b5;
                        break;
                    case 2:
                        b12 = 2;
                        break;
                    case 3:
                        b12 = b11;
                        break;
                    case 4:
                        b12 = 5;
                        break;
                    case 5:
                        b12 = b;
                        break;
                    case 6:
                    case 8:
                    default:
                        b12 = 1;
                        break;
                    case 7:
                        b12 = 3;
                        break;
                    case 9:
                        b12 = b2;
                        break;
                    case 10:
                        b12 = b3;
                        break;
                }
                if (b12 != this.H) {
                    this.H = b12;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b12).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: bv6
                        @Override // java.lang.Runnable
                        public final void run() {
                            fv6.this.k(build3);
                        }
                    });
                }
                if (m64Var.h() != 2) {
                    this.P = false;
                }
                if (m64Var.U() != null) {
                    this.R = false;
                    b13 = 10;
                } else {
                    b13 = 10;
                    if (yg2Var.h(10)) {
                        this.R = true;
                    }
                }
                int h = m64Var.h();
                if (!this.P) {
                    b6 = 5;
                } else if (!this.R) {
                    if (h == b11) {
                        z2 = true;
                        b6 = 11;
                    } else {
                        b6 = 12;
                        if (h == 2) {
                            byte b14 = this.y;
                            b6 = (b14 == 0 || b14 == 2 || b14 == 12) ? (byte) 2 : !m64Var.s() ? b3 : m64Var.v0() != 0 ? b13 : b;
                        } else if (h == 3) {
                            b6 = !m64Var.s() ? b11 : m64Var.v0() != 0 ? b5 : (byte) 3;
                        } else {
                            z2 = true;
                            if (h != 1 || this.y == 0) {
                                b6 = this.y;
                            }
                        }
                    }
                    if (this.y != b6) {
                        this.y = b6;
                        this.V = z2;
                        final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.y).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                        this.b.execute(new Runnable() { // from class: ev6
                            @Override // java.lang.Runnable
                            public final void run() {
                                fv6.this.m(build4);
                            }
                        });
                    }
                    if (yg2Var.h(1028)) {
                        lc3 lc3Var2 = this.c;
                        cl clVar3 = (cl) ((SparseArray) yg2Var.c).get(1028);
                        clVar3.getClass();
                        lc3Var2.b(clVar3);
                        return;
                    }
                    return;
                }
                z2 = true;
                if (this.y != b6) {
                }
                if (yg2Var.h(1028)) {
                }
            }
        }
        b11 = b4;
        r10 = 0;
        if (d(this.J)) {
        }
        if (d(this.K)) {
        }
        if (d(this.L)) {
        }
        switch (jv2.g(this.a).h()) {
        }
        if (b12 != this.H) {
        }
        if (m64Var.h() != 2) {
        }
        if (m64Var.U() != null) {
        }
        int h2 = m64Var.h();
        if (!this.P) {
        }
        z2 = true;
        if (this.y != b6) {
        }
        if (yg2Var.h(1028)) {
        }
    }

    @Override // dl
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override // dl
    public final void onSeekStarted(cl clVar) {
    }
}
