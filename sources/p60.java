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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p60 implements u20 {
    public static final ypb k = t2i.a(new o60(0));
    public final Context a;
    public final ach b;
    public final oc3 c;
    public final oag d;
    public df6 e;
    public irb f;
    public q10 g;
    public t10 h;
    public Looper i;
    public Context j;

    public p60(zzf zzfVar) {
        Context context = (Context) zzfVar.b;
        this.a = context;
        oc3 oc3Var = (oc3) zzfVar.c;
        oc3Var.getClass();
        this.c = oc3Var;
        this.b = (ach) zzfVar.d;
        this.g = (q10) zzfVar.e;
        this.d = context == null ? null : new oag(this);
        this.f = irb.a;
    }

    public final n60 a(t20 t20Var) {
        Context context;
        Context context2;
        try {
            int i = t20Var.h;
            int i2 = t20Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(t20Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : t20Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(t20Var.b).setChannelMask(t20Var.c).setEncoding(t20Var.a).build()).setTransferMode(1).setBufferSizeInBytes(t20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(t20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new n60(build, t20Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new r20();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new r20(e);
        }
    }

    public final q20 b(p20 p20Var) {
        e(p20Var);
        et4 et4Var = (et4) p20Var.a;
        n10 n10Var = (n10) p20Var.b;
        m20 a = this.c.a(n10Var, et4Var);
        q20 q20Var = new q20();
        byte b = 0;
        q20Var.d = (byte) 0;
        String str = et4Var.t;
        int i = et4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(n10Var, et4Var) != null : i == 2) {
            b = 2;
        }
        q20Var.d = b;
        boolean z = a.a;
        q20Var.a = z;
        boolean z2 = a.b;
        q20Var.b = z2;
        boolean z3 = a.c;
        q20Var.c = z3;
        if (!z && (z2 || z3)) {
            rfe.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        q20 q20Var2 = new q20();
        q20Var2.a = q20Var.a;
        q20Var2.b = q20Var.b;
        q20Var2.c = q20Var.c;
        q20Var2.d = q20Var.d;
        return q20Var2;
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
    public final t20 c(p20 p20Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        et4 et4Var = (et4) p20Var.a;
        boolean z4 = p20Var.d;
        n10 n10Var = (n10) p20Var.b;
        e(p20Var);
        String str = et4Var.t;
        int i4 = et4Var.O;
        int i5 = et4Var.N;
        int i6 = et4Var.P;
        int i7 = et4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            wyh.f(lbf.P(i7));
            if (i4 == -1) {
                i4 = lbf.v(i5);
            }
            i = lbf.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            m20 a = z4 ? this.c.a(n10Var, et4Var) : m20.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = xn7.c(str, et4Var.l);
                if (i4 == -1) {
                    i4 = lbf.v(i5);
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
                i2 = et4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                wyh.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = xsh.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = eoh.b(i7);
                    wyh.q(b2 != -2147483647);
                    b = xsh.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        s98.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = esh.b(i2, 8);
                    } else {
                        int b3 = eoh.b(i7);
                        wyh.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = xsh.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                s20 s20Var = new s20();
                n10 n10Var2 = n10.i;
                s20Var.i = -1;
                s20Var.b = i6;
                s20Var.c = i4;
                s20Var.a = i7;
                s20Var.f = max;
                s20Var.h = p20Var.e;
                s20Var.g = n10Var;
                boolean z5 = z3;
                s20Var.e = c != z5 ? z5 : false;
                s20Var.d = p20Var.g;
                s20Var.j = z2;
                s20Var.k = z;
                s20Var.i = p20Var.f;
                return new t20(s20Var);
            }
            Pair c3 = this.g.c(n10Var, et4Var);
            if (c3 == null) {
                throw new o20("Unable to configure passthrough for: " + et4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = et4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        wyh.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        s20 s20Var2 = new s20();
        n10 n10Var22 = n10.i;
        s20Var2.i = -1;
        s20Var2.b = i6;
        s20Var2.c = i4;
        s20Var2.a = i7;
        s20Var2.f = max2;
        s20Var2.h = p20Var.e;
        s20Var2.g = n10Var;
        boolean z52 = z3;
        s20Var2.e = c != z52 ? z52 : false;
        s20Var2.d = p20Var.g;
        s20Var2.j = z2;
        s20Var2.k = z;
        s20Var2.i = p20Var.f;
        return new t20(s20Var2);
    }

    public final void d() {
        jya jyaVar;
        df6 df6Var = this.e;
        if (df6Var != null) {
            df6Var.d();
        }
        t10 t10Var = this.h;
        if (t10Var != null) {
            Context context = (Context) t10Var.b;
            if (t10Var.a) {
                t10Var.r = null;
                k20.e(context).unregisterAudioDeviceCallback((r10) t10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (jyaVar = (jya) t10Var.n) != null) {
                    jyaVar.e();
                    t10Var.n = null;
                }
                context.unregisterReceiver((gl) t10Var.f);
                s10 s10Var = (s10) t10Var.h;
                if (s10Var != null) {
                    s10Var.a.unregisterContentObserver(s10Var);
                }
                t10Var.a = false;
            }
        }
    }

    public final void e(p20 p20Var) {
        q10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) p20Var.c;
        n10 n10Var = (n10) p20Var.b;
        f();
        t10 t10Var = this.h;
        if (t10Var == null) {
            Context context = this.a;
            if (context != null) {
                t10 t10Var2 = new t10(context, new l0(this, (byte) 26), n10Var, audioDeviceInfo);
                this.h = t10Var2;
                Handler handler = (Handler) t10Var2.d;
                Context context2 = (Context) t10Var2.b;
                if (t10Var2.a) {
                    b = (q10) t10Var2.r;
                    b.getClass();
                } else {
                    t10Var2.a = true;
                    s10 s10Var = (s10) t10Var2.h;
                    if (s10Var != null) {
                        s10Var.a.registerContentObserver(s10Var.b, false, s10Var);
                    }
                    k20.e(context2).registerAudioDeviceCallback((r10) t10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((jya) t10Var2.n) == null) {
                        t10Var2.n = new jya(context2, new qz(t10Var2, (byte) 6), Boolean.valueOf(lbf.T(context2)));
                    }
                    b = q10.b(context2, context2.registerReceiver((gl) t10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (n10) t10Var2.w, (AudioDeviceInfo) t10Var2.s, t10Var2.o());
                    t10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) t10Var.s)) {
                t10Var.s = audioDeviceInfo;
                Context context3 = (Context) t10Var.b;
                n10 n10Var2 = (n10) t10Var.w;
                List o = t10Var.o();
                gj9 gj9Var = q10.e;
                t10Var.p(q10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var2, audioDeviceInfo, o));
            }
            t10 t10Var3 = this.h;
            if (!Objects.equals(n10Var, (n10) t10Var3.w)) {
                t10Var3.w = n10Var;
                Context context4 = (Context) t10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) t10Var3.s;
                List o2 = t10Var3.o();
                gj9 gj9Var2 = q10.e;
                t10Var3.p(q10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var, audioDeviceInfo2, o2));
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
            rfe.b(q1i.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
