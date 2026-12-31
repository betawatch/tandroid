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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k60 implements p20 {
    public static final nib k = cbi.a(new j60(0));
    public final Context a;
    public final ojh b;
    public final za3 c;
    public final dig d;
    public pb6 e;
    public xjb f;
    public l10 g;
    public o10 h;
    public Looper i;
    public Context j;

    public k60(r7g r7gVar) {
        Context context = (Context) r7gVar.a;
        this.a = context;
        za3 za3Var = (za3) r7gVar.b;
        za3Var.getClass();
        this.c = za3Var;
        this.b = (ojh) r7gVar.c;
        this.g = (l10) r7gVar.d;
        this.d = context == null ? null : new dig(this);
        this.f = xjb.a;
    }

    public final i60 a(o20 o20Var) {
        Context context;
        Context context2;
        try {
            int i = o20Var.h;
            int i2 = o20Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(o20Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : o20Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(o20Var.b).setChannelMask(o20Var.c).setEncoding(o20Var.a).build()).setTransferMode(1).setBufferSizeInBytes(o20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(o20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new i60(build, o20Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new m20();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new m20(e);
        }
    }

    public final l20 b(k20 k20Var) {
        e(k20Var);
        qq4 qq4Var = (qq4) k20Var.a;
        i10 i10Var = (i10) k20Var.b;
        h20 a = this.c.a(i10Var, qq4Var);
        l20 l20Var = new l20();
        byte b = 0;
        l20Var.d = (byte) 0;
        String str = qq4Var.t;
        int i = qq4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(i10Var, qq4Var) != null : i == 2) {
            b = 2;
        }
        l20Var.d = b;
        boolean z = a.a;
        l20Var.a = z;
        boolean z2 = a.b;
        l20Var.b = z2;
        boolean z3 = a.c;
        l20Var.c = z3;
        if (!z && (z2 || z3)) {
            une.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        l20 l20Var2 = new l20();
        l20Var2.a = l20Var.a;
        l20Var2.b = l20Var.b;
        l20Var2.c = l20Var.c;
        l20Var2.d = l20Var.d;
        return l20Var2;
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
    public final o20 c(k20 k20Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        qq4 qq4Var = (qq4) k20Var.a;
        boolean z4 = k20Var.d;
        i10 i10Var = (i10) k20Var.b;
        e(k20Var);
        String str = qq4Var.t;
        int i4 = qq4Var.O;
        int i5 = qq4Var.N;
        int i6 = qq4Var.P;
        int i7 = qq4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            a7i.f(pjf.P(i7));
            if (i4 == -1) {
                i4 = pjf.v(i5);
            }
            i = pjf.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            h20 a = z4 ? this.c.a(i10Var, qq4Var) : h20.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = rj7.c(str, qq4Var.l);
                if (i4 == -1) {
                    i4 = pjf.v(i5);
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
                i2 = qq4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                a7i.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = h1i.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = lwh.b(i7);
                    a7i.q(b2 != -2147483647);
                    b = h1i.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        h58.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = b1i.a(i2, 8);
                    } else {
                        int b3 = lwh.b(i7);
                        a7i.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = h1i.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                n20 n20Var = new n20();
                i10 i10Var2 = i10.i;
                n20Var.i = -1;
                n20Var.b = i6;
                n20Var.c = i4;
                n20Var.a = i7;
                n20Var.f = max;
                n20Var.h = k20Var.e;
                n20Var.g = i10Var;
                boolean z5 = z3;
                n20Var.e = c != z5 ? z5 : false;
                n20Var.d = k20Var.g;
                n20Var.j = z2;
                n20Var.k = z;
                n20Var.i = k20Var.f;
                return new o20(n20Var);
            }
            Pair c3 = this.g.c(i10Var, qq4Var);
            if (c3 == null) {
                throw new j20("Unable to configure passthrough for: " + qq4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = qq4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        a7i.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        n20 n20Var2 = new n20();
        i10 i10Var22 = i10.i;
        n20Var2.i = -1;
        n20Var2.b = i6;
        n20Var2.c = i4;
        n20Var2.a = i7;
        n20Var2.f = max2;
        n20Var2.h = k20Var.e;
        n20Var2.g = i10Var;
        boolean z52 = z3;
        n20Var2.e = c != z52 ? z52 : false;
        n20Var2.d = k20Var.g;
        n20Var2.j = z2;
        n20Var2.k = z;
        n20Var2.i = k20Var.f;
        return new o20(n20Var2);
    }

    public final void d() {
        rra rraVar;
        pb6 pb6Var = this.e;
        if (pb6Var != null) {
            pb6Var.d();
        }
        o10 o10Var = this.h;
        if (o10Var != null) {
            Context context = (Context) o10Var.b;
            if (o10Var.a) {
                o10Var.r = null;
                f20.e(context).unregisterAudioDeviceCallback((m10) o10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (rraVar = (rra) o10Var.n) != null) {
                    rraVar.e();
                    o10Var.n = null;
                }
                context.unregisterReceiver((il) o10Var.f);
                n10 n10Var = (n10) o10Var.h;
                if (n10Var != null) {
                    n10Var.a.unregisterContentObserver(n10Var);
                }
                o10Var.a = false;
            }
        }
    }

    public final void e(k20 k20Var) {
        l10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) k20Var.c;
        i10 i10Var = (i10) k20Var.b;
        f();
        o10 o10Var = this.h;
        if (o10Var == null) {
            Context context = this.a;
            if (context != null) {
                o10 o10Var2 = new o10(context, new l0(this, (byte) 26), i10Var, audioDeviceInfo);
                this.h = o10Var2;
                Handler handler = (Handler) o10Var2.d;
                Context context2 = (Context) o10Var2.b;
                if (o10Var2.a) {
                    b = (l10) o10Var2.r;
                    b.getClass();
                } else {
                    o10Var2.a = true;
                    n10 n10Var = (n10) o10Var2.h;
                    if (n10Var != null) {
                        n10Var.a.registerContentObserver(n10Var.b, false, n10Var);
                    }
                    f20.e(context2).registerAudioDeviceCallback((m10) o10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((rra) o10Var2.n) == null) {
                        o10Var2.n = new rra(context2, new mz(o10Var2, (byte) 6), Boolean.valueOf(pjf.T(context2)));
                    }
                    b = l10.b(context2, context2.registerReceiver((il) o10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (i10) o10Var2.w, (AudioDeviceInfo) o10Var2.s, o10Var2.o());
                    o10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) o10Var.s)) {
                o10Var.s = audioDeviceInfo;
                Context context3 = (Context) o10Var.b;
                i10 i10Var2 = (i10) o10Var.w;
                List o = o10Var.o();
                wd9 wd9Var = l10.e;
                o10Var.p(l10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), i10Var2, audioDeviceInfo, o));
            }
            o10 o10Var3 = this.h;
            if (!Objects.equals(i10Var, (i10) o10Var3.w)) {
                o10Var3.w = i10Var;
                Context context4 = (Context) o10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) o10Var3.s;
                List o2 = o10Var3.o();
                wd9 wd9Var2 = l10.e;
                o10Var3.p(l10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), i10Var, audioDeviceInfo2, o2));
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
            une.b(pai.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
