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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g70 implements l30 {
    public static final vzb k = eof.a(new f70(0));
    public final Context a;
    public final sye b;
    public final sf3 c;
    public final ew6 d;
    public kl6 e;
    public f1c f;
    public h20 g;
    public k20 h;
    public Looper i;
    public Context j;

    public g70(omd omdVar) {
        Context context = (Context) omdVar.b;
        this.a = context;
        sf3 sf3Var = (sf3) omdVar.c;
        sf3Var.getClass();
        this.c = sf3Var;
        this.b = (sye) omdVar.d;
        this.g = (h20) omdVar.e;
        this.d = context == null ? null : new ew6(this);
        this.f = f1c.a;
    }

    public final e70 a(k30 k30Var) {
        Context context;
        Context context2;
        try {
            int i = k30Var.h;
            int i2 = k30Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(k30Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : k30Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(k30Var.b).setChannelMask(k30Var.c).setEncoding(k30Var.a).build()).setTransferMode(1).setBufferSizeInBytes(k30Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(k30Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new e70(build, k30Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new i30();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new i30(e);
        }
    }

    public final h30 b(g30 g30Var) {
        e(g30Var);
        ix4 ix4Var = (ix4) g30Var.a;
        e20 e20Var = (e20) g30Var.b;
        d30 a = this.c.a(e20Var, ix4Var);
        h30 h30Var = new h30();
        byte b = 0;
        h30Var.d = (byte) 0;
        String str = ix4Var.t;
        int i = ix4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(e20Var, ix4Var) != null : i == 2) {
            b = 2;
        }
        h30Var.d = b;
        boolean z = a.a;
        h30Var.a = z;
        boolean z2 = a.b;
        h30Var.b = z2;
        boolean z3 = a.c;
        h30Var.c = z3;
        if (!z && (z2 || z3)) {
            w5c.h("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        h30 h30Var2 = new h30();
        h30Var2.a = h30Var.a;
        h30Var2.b = h30Var.b;
        h30Var2.c = h30Var.c;
        h30Var2.d = h30Var.d;
        return h30Var2;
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
    public final k30 c(g30 g30Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        ix4 ix4Var = (ix4) g30Var.a;
        boolean z4 = g30Var.d;
        e20 e20Var = (e20) g30Var.b;
        e(g30Var);
        String str = ix4Var.t;
        int i4 = ix4Var.O;
        int i5 = ix4Var.N;
        int i6 = ix4Var.P;
        int i7 = ix4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            alf.f(ayc.P(i7));
            if (i4 == -1) {
                i4 = ayc.v(i5);
            }
            i = ayc.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            d30 a = z4 ? this.c.a(e20Var, ix4Var) : d30.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = zt7.c(str, ix4Var.l);
                if (i4 == -1) {
                    i4 = ayc.v(i5);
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
                i2 = ix4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                alf.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = oef.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = u9f.b(i7);
                    alf.q(b2 != -2147483647);
                    b = oef.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        qf8.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = fef.b(i2, 8);
                    } else {
                        int b3 = u9f.b(i7);
                        alf.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = oef.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                j30 j30Var = new j30();
                e20 e20Var2 = e20.i;
                j30Var.i = -1;
                j30Var.b = i6;
                j30Var.c = i4;
                j30Var.a = i7;
                j30Var.f = max;
                j30Var.h = g30Var.e;
                j30Var.g = e20Var;
                boolean z5 = z3;
                j30Var.e = c != z5 ? z5 : false;
                j30Var.d = g30Var.g;
                j30Var.j = z2;
                j30Var.k = z;
                j30Var.i = g30Var.f;
                return new k30(j30Var);
            }
            Pair c3 = this.g.c(e20Var, ix4Var);
            if (c3 == null) {
                throw new f30("Unable to configure passthrough for: " + ix4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = ix4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        alf.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        j30 j30Var2 = new j30();
        e20 e20Var22 = e20.i;
        j30Var2.i = -1;
        j30Var2.b = i6;
        j30Var2.c = i4;
        j30Var2.a = i7;
        j30Var2.f = max2;
        j30Var2.h = g30Var.e;
        j30Var2.g = e20Var;
        boolean z52 = z3;
        j30Var2.e = c != z52 ? z52 : false;
        j30Var2.d = g30Var.g;
        j30Var2.j = z2;
        j30Var2.k = z;
        j30Var2.i = g30Var.f;
        return new k30(j30Var2);
    }

    public final void d() {
        x7b x7bVar;
        kl6 kl6Var = this.e;
        if (kl6Var != null) {
            kl6Var.d();
        }
        k20 k20Var = this.h;
        if (k20Var != null) {
            Context context = (Context) k20Var.b;
            if (k20Var.a) {
                k20Var.r = null;
                b30.e(context).unregisterAudioDeviceCallback((i20) k20Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (x7bVar = (x7b) k20Var.n) != null) {
                    x7bVar.e();
                    k20Var.n = null;
                }
                context.unregisterReceiver((vl) k20Var.f);
                j20 j20Var = (j20) k20Var.h;
                if (j20Var != null) {
                    j20Var.a.unregisterContentObserver(j20Var);
                }
                k20Var.a = false;
            }
        }
    }

    public final void e(g30 g30Var) {
        h20 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) g30Var.c;
        e20 e20Var = (e20) g30Var.b;
        f();
        k20 k20Var = this.h;
        if (k20Var == null) {
            Context context = this.a;
            if (context != null) {
                k20 k20Var2 = new k20(context, new l0(this, (byte) 26), e20Var, audioDeviceInfo);
                this.h = k20Var2;
                Handler handler = (Handler) k20Var2.d;
                Context context2 = (Context) k20Var2.b;
                if (k20Var2.a) {
                    b = (h20) k20Var2.r;
                    b.getClass();
                } else {
                    k20Var2.a = true;
                    j20 j20Var = (j20) k20Var2.h;
                    if (j20Var != null) {
                        j20Var.a.registerContentObserver(j20Var.b, false, j20Var);
                    }
                    b30.e(context2).registerAudioDeviceCallback((i20) k20Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((x7b) k20Var2.n) == null) {
                        k20Var2.n = new x7b(context2, new h00(k20Var2, (byte) 6), Boolean.valueOf(ayc.T(context2)));
                    }
                    b = h20.b(context2, context2.registerReceiver((vl) k20Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (e20) k20Var2.w, (AudioDeviceInfo) k20Var2.s, k20Var2.n());
                    k20Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) k20Var.s)) {
                k20Var.s = audioDeviceInfo;
                Context context3 = (Context) k20Var.b;
                e20 e20Var2 = (e20) k20Var.w;
                List n = k20Var.n();
                zq9 zq9Var = h20.e;
                k20Var.o(h20.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e20Var2, audioDeviceInfo, n));
            }
            k20 k20Var3 = this.h;
            if (!Objects.equals(e20Var, (e20) k20Var3.w)) {
                k20Var3.w = e20Var;
                Context context4 = (Context) k20Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) k20Var3.s;
                List n2 = k20Var3.n();
                zq9 zq9Var2 = h20.e;
                k20Var3.o(h20.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e20Var, audioDeviceInfo2, n2));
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
            w5c.h(wnf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
