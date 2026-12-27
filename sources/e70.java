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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e70 implements j30 {
    public static final ozb k = q7h.a(new d70(0));
    public final Context a;
    public final yhg b;
    public final kf3 c;
    public final xv6 d;
    public el6 e;
    public y0c f;
    public f20 g;
    public i20 h;
    public Looper i;
    public Context j;

    public e70(t5f t5fVar) {
        Context context = (Context) t5fVar.b;
        this.a = context;
        kf3 kf3Var = (kf3) t5fVar.c;
        kf3Var.getClass();
        this.c = kf3Var;
        this.b = (yhg) t5fVar.d;
        this.g = (f20) t5fVar.e;
        this.d = context == null ? null : new xv6(this);
        this.f = y0c.a;
    }

    public final c70 a(i30 i30Var) {
        Context context;
        Context context2;
        try {
            int i = i30Var.h;
            int i2 = i30Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(i30Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : i30Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(i30Var.b).setChannelMask(i30Var.c).setEncoding(i30Var.a).build()).setTransferMode(1).setBufferSizeInBytes(i30Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(i30Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new c70(build, i30Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new g30();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new g30(e);
        }
    }

    public final f30 b(e30 e30Var) {
        e(e30Var);
        cx4 cx4Var = (cx4) e30Var.a;
        c20 c20Var = (c20) e30Var.b;
        b30 a = this.c.a(c20Var, cx4Var);
        f30 f30Var = new f30();
        byte b = 0;
        f30Var.d = (byte) 0;
        String str = cx4Var.t;
        int i = cx4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(c20Var, cx4Var) != null : i == 2) {
            b = 2;
        }
        f30Var.d = b;
        boolean z = a.a;
        f30Var.a = z;
        boolean z2 = a.b;
        f30Var.b = z2;
        boolean z3 = a.c;
        f30Var.c = z3;
        if (!z && (z2 || z3)) {
            dld.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        f30 f30Var2 = new f30();
        f30Var2.a = f30Var.a;
        f30Var2.b = f30Var.b;
        f30Var2.c = f30Var.c;
        f30Var2.d = f30Var.d;
        return f30Var2;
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
    public final i30 c(e30 e30Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        cx4 cx4Var = (cx4) e30Var.a;
        boolean z4 = e30Var.d;
        c20 c20Var = (c20) e30Var.b;
        e(e30Var);
        String str = cx4Var.t;
        int i4 = cx4Var.O;
        int i5 = cx4Var.N;
        int i6 = cx4Var.P;
        int i7 = cx4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            i4h.f(ghe.P(i7));
            if (i4 == -1) {
                i4 = ghe.v(i5);
            }
            i = ghe.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            b30 a = z4 ? this.c.a(c20Var, cx4Var) : b30.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = vt7.c(str, cx4Var.l);
                if (i4 == -1) {
                    i4 = ghe.v(i5);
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
                i2 = cx4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                i4h.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = wxg.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = etg.b(i7);
                    i4h.q(b2 != -2147483647);
                    b = wxg.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        lf8.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = pxg.b(i2, 8);
                    } else {
                        int b3 = etg.b(i7);
                        i4h.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = wxg.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                h30 h30Var = new h30();
                c20 c20Var2 = c20.i;
                h30Var.i = -1;
                h30Var.b = i6;
                h30Var.c = i4;
                h30Var.a = i7;
                h30Var.f = max;
                h30Var.h = e30Var.e;
                h30Var.g = c20Var;
                boolean z5 = z3;
                h30Var.e = c != z5 ? z5 : false;
                h30Var.d = e30Var.g;
                h30Var.j = z2;
                h30Var.k = z;
                h30Var.i = e30Var.f;
                return new i30(h30Var);
            }
            Pair c3 = this.g.c(c20Var, cx4Var);
            if (c3 == null) {
                throw new d30("Unable to configure passthrough for: " + cx4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = cx4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        i4h.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        h30 h30Var2 = new h30();
        c20 c20Var22 = c20.i;
        h30Var2.i = -1;
        h30Var2.b = i6;
        h30Var2.c = i4;
        h30Var2.a = i7;
        h30Var2.f = max2;
        h30Var2.h = e30Var.e;
        h30Var2.g = c20Var;
        boolean z52 = z3;
        h30Var2.e = c != z52 ? z52 : false;
        h30Var2.d = e30Var.g;
        h30Var2.j = z2;
        h30Var2.k = z;
        h30Var2.i = e30Var.f;
        return new i30(h30Var2);
    }

    public final void d() {
        q7b q7bVar;
        el6 el6Var = this.e;
        if (el6Var != null) {
            el6Var.d();
        }
        i20 i20Var = this.h;
        if (i20Var != null) {
            Context context = (Context) i20Var.b;
            if (i20Var.a) {
                i20Var.r = null;
                z20.e(context).unregisterAudioDeviceCallback((g20) i20Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (q7bVar = (q7b) i20Var.n) != null) {
                    q7bVar.e();
                    i20Var.n = null;
                }
                context.unregisterReceiver((tl) i20Var.f);
                h20 h20Var = (h20) i20Var.h;
                if (h20Var != null) {
                    h20Var.a.unregisterContentObserver(h20Var);
                }
                i20Var.a = false;
            }
        }
    }

    public final void e(e30 e30Var) {
        f20 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) e30Var.c;
        c20 c20Var = (c20) e30Var.b;
        f();
        i20 i20Var = this.h;
        if (i20Var == null) {
            Context context = this.a;
            if (context != null) {
                i20 i20Var2 = new i20(context, new l0(this, (byte) 26), c20Var, audioDeviceInfo);
                this.h = i20Var2;
                Handler handler = (Handler) i20Var2.d;
                Context context2 = (Context) i20Var2.b;
                if (i20Var2.a) {
                    b = (f20) i20Var2.r;
                    b.getClass();
                } else {
                    i20Var2.a = true;
                    h20 h20Var = (h20) i20Var2.h;
                    if (h20Var != null) {
                        h20Var.a.registerContentObserver(h20Var.b, false, h20Var);
                    }
                    z20.e(context2).registerAudioDeviceCallback((g20) i20Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((q7b) i20Var2.n) == null) {
                        i20Var2.n = new q7b(context2, new f00(i20Var2, (byte) 6), Boolean.valueOf(ghe.T(context2)));
                    }
                    b = f20.b(context2, context2.registerReceiver((tl) i20Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (c20) i20Var2.w, (AudioDeviceInfo) i20Var2.s, i20Var2.o());
                    i20Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) i20Var.s)) {
                i20Var.s = audioDeviceInfo;
                Context context3 = (Context) i20Var.b;
                c20 c20Var2 = (c20) i20Var.w;
                List o = i20Var.o();
                tq9 tq9Var = f20.e;
                i20Var.p(f20.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var2, audioDeviceInfo, o));
            }
            i20 i20Var3 = this.h;
            if (!Objects.equals(c20Var, (c20) i20Var3.w)) {
                i20Var3.w = c20Var;
                Context context4 = (Context) i20Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) i20Var3.s;
                List o2 = i20Var3.o();
                tq9 tq9Var2 = f20.e;
                i20Var3.p(f20.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var, audioDeviceInfo2, o2));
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
            dld.b(h7h.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
