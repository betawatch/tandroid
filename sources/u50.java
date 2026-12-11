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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u50 implements a20 {
    public static final vnb k = s8f.a(new t50((byte) 0));
    public final Context a;
    public final hm7 b;
    public final mc3 c;
    public final no6 d;
    public wd6 e;
    public epb f;
    public a10 g;
    public d10 h;
    public Looper i;
    public Context j;

    public u50(k7d k7dVar) {
        Context context = (Context) k7dVar.a;
        this.a = context;
        mc3 mc3Var = (mc3) k7dVar.b;
        mc3Var.getClass();
        this.c = mc3Var;
        this.b = (hm7) k7dVar.c;
        this.g = (a10) k7dVar.d;
        this.d = context == null ? null : new no6(this);
        this.f = epb.a;
    }

    public final s50 a(z10 z10Var) {
        Context context;
        Context context2;
        try {
            int i = z10Var.h;
            int i2 = z10Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(z10Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : z10Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(z10Var.b).setChannelMask(z10Var.c).setEncoding(z10Var.a).build()).setTransferMode(1).setBufferSizeInBytes(z10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(z10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new s50(build, z10Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new x10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new x10(e);
        }
    }

    public final w10 b(v10 v10Var) {
        e(v10Var);
        sr4 sr4Var = (sr4) v10Var.a;
        x00 x00Var = (x00) v10Var.b;
        s10 a = this.c.a(x00Var, sr4Var);
        w10 w10Var = new w10();
        byte b = 0;
        w10Var.d = (byte) 0;
        String str = sr4Var.t;
        int i = sr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(x00Var, sr4Var) != null : i == 2) {
            b = 2;
        }
        w10Var.d = b;
        boolean z = a.a;
        w10Var.a = z;
        boolean z2 = a.b;
        w10Var.b = z2;
        boolean z3 = a.c;
        w10Var.c = z3;
        if (!z && (z2 || z3)) {
            xpb.d("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        w10 w10Var2 = new w10();
        w10Var2.a = w10Var.a;
        w10Var2.b = w10Var.b;
        w10Var2.c = w10Var.c;
        w10Var2.d = w10Var.d;
        return w10Var2;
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
    public final z10 c(v10 v10Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        sr4 sr4Var = (sr4) v10Var.a;
        boolean z4 = v10Var.d;
        x00 x00Var = (x00) v10Var.b;
        e(v10Var);
        String str = sr4Var.t;
        int i4 = sr4Var.O;
        int i5 = sr4Var.N;
        int i6 = sr4Var.P;
        int i7 = sr4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            g5f.f(nkc.N(i7));
            if (i4 == -1) {
                i4 = nkc.t(i5);
            }
            i = nkc.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            s10 a = z4 ? this.c.a(x00Var, sr4Var) : s10.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = tl7.c(str, sr4Var.l);
                if (i4 == -1) {
                    i4 = nkc.t(i5);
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
                i2 = sr4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                g5f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = aze.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = vte.b(i7);
                    g5f.p(b2 != -2147483647);
                    b = aze.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        dc8.i();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = wye.b(i2, 8);
                    } else {
                        int b3 = vte.b(i7);
                        g5f.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = aze.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                y10 y10Var = new y10();
                x00 x00Var2 = x00.i;
                y10Var.i = -1;
                y10Var.b = i6;
                y10Var.c = i4;
                y10Var.a = i7;
                y10Var.f = max;
                y10Var.h = v10Var.e;
                y10Var.g = x00Var;
                boolean z5 = z3;
                y10Var.e = c != z5 ? z5 : false;
                y10Var.d = v10Var.g;
                y10Var.j = z2;
                y10Var.k = z;
                y10Var.i = v10Var.f;
                return new z10(y10Var);
            }
            Pair c3 = this.g.c(x00Var, sr4Var);
            if (c3 == null) {
                throw new u10("Unable to configure passthrough for: " + sr4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = sr4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        g5f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        y10 y10Var2 = new y10();
        x00 x00Var22 = x00.i;
        y10Var2.i = -1;
        y10Var2.b = i6;
        y10Var2.c = i4;
        y10Var2.a = i7;
        y10Var2.f = max2;
        y10Var2.h = v10Var.e;
        y10Var2.g = x00Var;
        boolean z52 = z3;
        y10Var2.e = c != z52 ? z52 : false;
        y10Var2.d = v10Var.g;
        y10Var2.j = z2;
        y10Var2.k = z;
        y10Var2.i = v10Var.f;
        return new z10(y10Var2);
    }

    public final void d() {
        qwa qwaVar;
        wd6 wd6Var = this.e;
        if (wd6Var != null) {
            wd6Var.d();
        }
        d10 d10Var = this.h;
        if (d10Var != null) {
            Context context = (Context) d10Var.b;
            if (d10Var.a) {
                d10Var.r = null;
                q10.e(context).unregisterAudioDeviceCallback((b10) d10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (qwaVar = (qwa) d10Var.n) != null) {
                    qwaVar.e();
                    d10Var.n = null;
                }
                context.unregisterReceiver((tk) d10Var.f);
                c10 c10Var = (c10) d10Var.h;
                if (c10Var != null) {
                    c10Var.a.unregisterContentObserver(c10Var);
                }
                d10Var.a = false;
            }
        }
    }

    public final void e(v10 v10Var) {
        a10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) v10Var.c;
        x00 x00Var = (x00) v10Var.b;
        f();
        d10 d10Var = this.h;
        if (d10Var == null) {
            Context context = this.a;
            if (context != null) {
                d10 d10Var2 = new d10(context, new m0(this, (byte) 24), x00Var, audioDeviceInfo);
                this.h = d10Var2;
                Handler handler = (Handler) d10Var2.d;
                Context context2 = (Context) d10Var2.b;
                if (d10Var2.a) {
                    b = (a10) d10Var2.r;
                    b.getClass();
                } else {
                    d10Var2.a = true;
                    c10 c10Var = (c10) d10Var2.h;
                    if (c10Var != null) {
                        c10Var.a.registerContentObserver(c10Var.b, false, c10Var);
                    }
                    q10.e(context2).registerAudioDeviceCallback((b10) d10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((qwa) d10Var2.n) == null) {
                        d10Var2.n = new qwa(context2, new tz(d10Var2, (byte) 4), Boolean.valueOf(nkc.Q(context2)));
                    }
                    b = a10.b(context2, context2.registerReceiver((tk) d10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (x00) d10Var2.w, (AudioDeviceInfo) d10Var2.s, d10Var2.m());
                    d10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) d10Var.s)) {
                d10Var.s = audioDeviceInfo;
                Context context3 = (Context) d10Var.b;
                x00 x00Var2 = (x00) d10Var.w;
                List m = d10Var.m();
                dh9 dh9Var = a10.e;
                d10Var.n(a10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), x00Var2, audioDeviceInfo, m));
            }
            d10 d10Var3 = this.h;
            if (!Objects.equals(x00Var, (x00) d10Var3.w)) {
                d10Var3.w = x00Var;
                Context context4 = (Context) d10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) d10Var3.s;
                List m2 = d10Var3.m();
                dh9 dh9Var2 = a10.e;
                d10Var3.n(a10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), x00Var, audioDeviceInfo2, m2));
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
            xpb.d(k8f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
