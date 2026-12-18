// default package

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import j$.util.Objects;
import java.math.RoundingMode;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g60 implements k20 {
    public static final sxb k = rlf.a(new f60(0));
    public final Context a;
    public final ewe b;
    public final oe3 c;
    public final uu6 d;
    public bk6 e;
    public dzb f;
    public h10 g;
    public k10 h;
    public Looper i;
    public Context j;

    public g60(zjd zjdVar) {
        Context context = (Context) zjdVar.b;
        this.a = context;
        oe3 oe3Var = (oe3) zjdVar.c;
        oe3Var.getClass();
        this.c = oe3Var;
        this.b = (ewe) zjdVar.d;
        this.g = (h10) zjdVar.e;
        this.d = context == null ? null : new uu6(this);
        this.f = dzb.a;
    }

    public final e60 a(j20 j20Var) {
        Context context;
        Context context2;
        try {
            int i = j20Var.h;
            int i2 = j20Var.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(j20Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : j20Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(j20Var.b).setChannelMask(j20Var.c).setEncoding(j20Var.a).build()).setTransferMode(1).setBufferSizeInBytes(j20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(j20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new e60(build, j20Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new h20();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new h20(e);
        }
    }

    public final g20 b(f20 f20Var) {
        e(f20Var);
        ew4 ew4Var = (ew4) f20Var.a;
        e10 e10Var = (e10) f20Var.b;
        c20 a = this.c.a(e10Var, ew4Var);
        g20 g20Var = new g20();
        byte b = 0;
        g20Var.d = (byte) 0;
        String str = ew4Var.t;
        int i = ew4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(e10Var, ew4Var) != null : i == 2) {
            b = 2;
        }
        g20Var.d = b;
        boolean z = a.a;
        g20Var.a = z;
        boolean z2 = a.b;
        g20Var.b = z2;
        boolean z3 = a.c;
        g20Var.c = z3;
        if (!z && (z2 || z3)) {
            wzb.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        g20 g20Var2 = new g20();
        g20Var2.a = g20Var.a;
        g20Var2.b = g20Var.b;
        g20Var2.c = g20Var.c;
        g20Var2.d = g20Var.d;
        return g20Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j20 c(f20 f20Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        ew4 ew4Var = (ew4) f20Var.a;
        boolean z4 = f20Var.d;
        e10 e10Var = (e10) f20Var.b;
        e(f20Var);
        String str = ew4Var.t;
        int i4 = ew4Var.O;
        int i5 = ew4Var.N;
        int i6 = ew4Var.P;
        int i7 = ew4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            nif.f(ovc.P(i7));
            if (i4 == -1) {
                i4 = ovc.v(i5);
            }
            i = ovc.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            c20 a = z4 ? this.c.a(e10Var, ew4Var) : c20.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = ns7.c(str, ew4Var.l);
                if (i4 == -1) {
                    i4 = ovc.v(i5);
                }
                if ((c2 == 11 || c2 == 12) && i6 >= 16000 && !((Boolean) k.get()).booleanValue()) {
                    if (c2 == 12 && i5 == 2) {
                        i4 = 4;
                    }
                    i6 /= 2;
                    c2 = 10;
                }
                z = a.b;
                i7 = c2;
                i = -1;
                c = 1;
                z2 = true;
                i2 = ew4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                nif.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = bcf.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = h7f.b(i7);
                    nif.q(b2 != -2147483647);
                    b = bcf.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        ce8.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = sbf.b(i2, 8);
                    } else {
                        int b3 = h7f.b(i7);
                        nif.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = bcf.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                i20 i20Var = new i20();
                e10 e10Var2 = e10.i;
                i20Var.i = -1;
                i20Var.b = i6;
                i20Var.c = i4;
                i20Var.a = i7;
                i20Var.f = max;
                i20Var.h = f20Var.e;
                i20Var.g = e10Var;
                boolean z5 = z3;
                i20Var.e = c != z5 ? z5 : false;
                i20Var.d = f20Var.g;
                i20Var.j = z2;
                i20Var.k = z;
                i20Var.i = f20Var.f;
                return new j20(i20Var);
            }
            Pair c3 = this.g.c(e10Var, ew4Var);
            if (c3 == null) {
                throw new e20("Unable to configure passthrough for: " + ew4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = ew4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        nif.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        i20 i20Var2 = new i20();
        e10 e10Var22 = e10.i;
        i20Var2.i = -1;
        i20Var2.b = i6;
        i20Var2.c = i4;
        i20Var2.a = i7;
        i20Var2.f = max2;
        i20Var2.h = f20Var.e;
        i20Var2.g = e10Var;
        boolean z52 = z3;
        i20Var2.e = c != z52 ? z52 : false;
        i20Var2.d = f20Var.g;
        i20Var2.j = z2;
        i20Var2.k = z;
        i20Var2.i = f20Var.f;
        return new j20(i20Var2);
    }

    public final void d() {
        b6b b6bVar;
        bk6 bk6Var = this.e;
        if (bk6Var != null) {
            bk6Var.d();
        }
        k10 k10Var = this.h;
        if (k10Var != null) {
            Context context = (Context) k10Var.b;
            if (k10Var.a) {
                k10Var.r = null;
                a20.e(context).unregisterAudioDeviceCallback((i10) k10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (b6bVar = (b6b) k10Var.n) != null) {
                    b6bVar.e();
                    k10Var.n = null;
                }
                context.unregisterReceiver((vk) k10Var.f);
                j10 j10Var = (j10) k10Var.h;
                if (j10Var != null) {
                    j10Var.a.unregisterContentObserver(j10Var);
                }
                k10Var.a = false;
            }
        }
    }

    public final void e(f20 f20Var) {
        h10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) f20Var.c;
        e10 e10Var = (e10) f20Var.b;
        f();
        k10 k10Var = this.h;
        if (k10Var == null) {
            Context context = this.a;
            if (context != null) {
                k10 k10Var2 = new k10(context, new l0(this, (byte) 24), e10Var, audioDeviceInfo);
                this.h = k10Var2;
                Handler handler = (Handler) k10Var2.d;
                Context context2 = (Context) k10Var2.b;
                if (k10Var2.a) {
                    b = (h10) k10Var2.r;
                    b.getClass();
                } else {
                    k10Var2.a = true;
                    j10 j10Var = (j10) k10Var2.h;
                    if (j10Var != null) {
                        j10Var.a.registerContentObserver(j10Var.b, false, j10Var);
                    }
                    a20.e(context2).registerAudioDeviceCallback((i10) k10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((b6b) k10Var2.n) == null) {
                        k10Var2.n = new b6b(context2, new a00(k10Var2, (byte) 4), Boolean.valueOf(ovc.T(context2)));
                    }
                    b = h10.b(context2, context2.registerReceiver((vk) k10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (e10) k10Var2.w, (AudioDeviceInfo) k10Var2.s, k10Var2.m());
                    k10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) k10Var.s)) {
                k10Var.s = audioDeviceInfo;
                Context context3 = (Context) k10Var.b;
                e10 e10Var2 = (e10) k10Var.w;
                List m = k10Var.m();
                hp9 hp9Var = h10.e;
                k10Var.n(h10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e10Var2, audioDeviceInfo, m));
            }
            k10 k10Var3 = this.h;
            if (!Objects.equals(e10Var, (e10) k10Var3.w)) {
                k10Var3.w = e10Var;
                Context context4 = (Context) k10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) k10Var3.s;
                List m2 = k10Var3.m();
                hp9 hp9Var2 = h10.e;
                k10Var3.n(h10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e10Var, audioDeviceInfo2, m2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == myLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = myLooper != null ? myLooper.getThread().getName() : "null";
        if (z) {
            this.i = myLooper;
        } else {
            wzb.b(jlf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
