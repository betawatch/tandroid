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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u50 implements b20 {
    public static final znb k = b9f.a(new t50((byte) 0));
    public final Context a;
    public final um7 b;
    public final oc3 c;
    public final oo6 d;
    public xd6 e;
    public ipb f;
    public b10 g;
    public e10 h;
    public Looper i;
    public Context j;

    public u50(t7d t7dVar) {
        Context context = (Context) t7dVar.a;
        this.a = context;
        oc3 oc3Var = (oc3) t7dVar.b;
        oc3Var.getClass();
        this.c = oc3Var;
        this.b = (um7) t7dVar.c;
        this.g = (b10) t7dVar.d;
        this.d = context == null ? null : new oo6(this);
        this.f = ipb.a;
    }

    public final s50 a(a20 a20Var) {
        Context context;
        Context context2;
        try {
            int i = a20Var.h;
            int i2 = a20Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(a20Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : a20Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(a20Var.b).setChannelMask(a20Var.c).setEncoding(a20Var.a).build()).setTransferMode(1).setBufferSizeInBytes(a20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(a20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new s50(build, a20Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new y10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new y10(e);
        }
    }

    public final x10 b(w10 w10Var) {
        e(w10Var);
        ur4 ur4Var = (ur4) w10Var.a;
        y00 y00Var = (y00) w10Var.b;
        t10 a = this.c.a(y00Var, ur4Var);
        x10 x10Var = new x10();
        byte b = 0;
        x10Var.d = (byte) 0;
        String str = ur4Var.t;
        int i = ur4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(y00Var, ur4Var) != null : i == 2) {
            b = 2;
        }
        x10Var.d = b;
        boolean z = a.a;
        x10Var.a = z;
        boolean z2 = a.b;
        x10Var.b = z2;
        boolean z3 = a.c;
        x10Var.c = z3;
        if (!z && (z2 || z3)) {
            bqb.d("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        x10 x10Var2 = new x10();
        x10Var2.a = x10Var.a;
        x10Var2.b = x10Var.b;
        x10Var2.c = x10Var.c;
        x10Var2.d = x10Var.d;
        return x10Var2;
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
    public final a20 c(w10 w10Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        ur4 ur4Var = (ur4) w10Var.a;
        boolean z4 = w10Var.d;
        y00 y00Var = (y00) w10Var.b;
        e(w10Var);
        String str = ur4Var.t;
        int i4 = ur4Var.O;
        int i5 = ur4Var.N;
        int i6 = ur4Var.P;
        int i7 = ur4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            p5f.f(wkc.N(i7));
            if (i4 == -1) {
                i4 = wkc.t(i5);
            }
            i = wkc.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            t10 a = z4 ? this.c.a(y00Var, ur4Var) : t10.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = gm7.c(str, ur4Var.l);
                if (i4 == -1) {
                    i4 = wkc.t(i5);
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
                i2 = ur4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                p5f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = jze.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = due.b(i7);
                    p5f.p(b2 != -2147483647);
                    b = jze.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        mc8.i();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = fze.b(i2, 8);
                    } else {
                        int b3 = due.b(i7);
                        p5f.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = jze.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                z10 z10Var = new z10();
                y00 y00Var2 = y00.i;
                z10Var.i = -1;
                z10Var.b = i6;
                z10Var.c = i4;
                z10Var.a = i7;
                z10Var.f = max;
                z10Var.h = w10Var.e;
                z10Var.g = y00Var;
                boolean z5 = z3;
                z10Var.e = c != z5 ? z5 : false;
                z10Var.d = w10Var.g;
                z10Var.j = z2;
                z10Var.k = z;
                z10Var.i = w10Var.f;
                return new a20(z10Var);
            }
            Pair c3 = this.g.c(y00Var, ur4Var);
            if (c3 == null) {
                throw new v10("Unable to configure passthrough for: " + ur4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = ur4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        p5f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        z10 z10Var2 = new z10();
        y00 y00Var22 = y00.i;
        z10Var2.i = -1;
        z10Var2.b = i6;
        z10Var2.c = i4;
        z10Var2.a = i7;
        z10Var2.f = max2;
        z10Var2.h = w10Var.e;
        z10Var2.g = y00Var;
        boolean z52 = z3;
        z10Var2.e = c != z52 ? z52 : false;
        z10Var2.d = w10Var.g;
        z10Var2.j = z2;
        z10Var2.k = z;
        z10Var2.i = w10Var.f;
        return new a20(z10Var2);
    }

    public final void d() {
        wwa wwaVar;
        xd6 xd6Var = this.e;
        if (xd6Var != null) {
            xd6Var.d();
        }
        e10 e10Var = this.h;
        if (e10Var != null) {
            Context context = (Context) e10Var.b;
            if (e10Var.a) {
                e10Var.r = null;
                r10.e(context).unregisterAudioDeviceCallback((c10) e10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (wwaVar = (wwa) e10Var.n) != null) {
                    wwaVar.e();
                    e10Var.n = null;
                }
                context.unregisterReceiver((uk) e10Var.f);
                d10 d10Var = (d10) e10Var.h;
                if (d10Var != null) {
                    d10Var.a.unregisterContentObserver(d10Var);
                }
                e10Var.a = false;
            }
        }
    }

    public final void e(w10 w10Var) {
        b10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) w10Var.c;
        y00 y00Var = (y00) w10Var.b;
        f();
        e10 e10Var = this.h;
        if (e10Var == null) {
            Context context = this.a;
            if (context != null) {
                e10 e10Var2 = new e10(context, new m0(this, (byte) 24), y00Var, audioDeviceInfo);
                this.h = e10Var2;
                Handler handler = (Handler) e10Var2.d;
                Context context2 = (Context) e10Var2.b;
                if (e10Var2.a) {
                    b = (b10) e10Var2.r;
                    b.getClass();
                } else {
                    e10Var2.a = true;
                    d10 d10Var = (d10) e10Var2.h;
                    if (d10Var != null) {
                        d10Var.a.registerContentObserver(d10Var.b, false, d10Var);
                    }
                    r10.e(context2).registerAudioDeviceCallback((c10) e10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((wwa) e10Var2.n) == null) {
                        e10Var2.n = new wwa(context2, new bz(e10Var2, (byte) 5), Boolean.valueOf(wkc.Q(context2)));
                    }
                    b = b10.b(context2, context2.registerReceiver((uk) e10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (y00) e10Var2.w, (AudioDeviceInfo) e10Var2.s, e10Var2.m());
                    e10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) e10Var.s)) {
                e10Var.s = audioDeviceInfo;
                Context context3 = (Context) e10Var.b;
                y00 y00Var2 = (y00) e10Var.w;
                List m = e10Var.m();
                mh9 mh9Var = b10.e;
                e10Var.n(b10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var2, audioDeviceInfo, m));
            }
            e10 e10Var3 = this.h;
            if (!Objects.equals(y00Var, (y00) e10Var3.w)) {
                e10Var3.w = y00Var;
                Context context4 = (Context) e10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) e10Var3.s;
                List m2 = e10Var3.m();
                mh9 mh9Var2 = b10.e;
                e10Var3.n(b10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var, audioDeviceInfo2, m2));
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
            bqb.d(t8f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
