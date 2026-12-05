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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class k50 implements r10 {
    public static final vmb k = b8f.a(new j50((byte) 0));
    public final Context a;
    public final il7 b;
    public final ec3 c;
    public final ng9 d;
    public nc6 e;
    public eob f;
    public r00 g;
    public u00 h;
    public Looper i;
    public Context j;

    public k50(s6d s6dVar) {
        Context context = (Context) s6dVar.b;
        this.a = context;
        ec3 ec3Var = (ec3) s6dVar.c;
        ec3Var.getClass();
        this.c = ec3Var;
        this.b = (il7) s6dVar.d;
        this.g = (r00) s6dVar.e;
        this.d = context == null ? null : new ng9(this, (byte) 8);
        this.f = eob.a;
    }

    public final i50 a(q10 q10Var) {
        Context context;
        Context context2;
        try {
            int i = q10Var.h;
            int i2 = q10Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(q10Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : q10Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(q10Var.b).setChannelMask(q10Var.c).setEncoding(q10Var.a).build()).setTransferMode(1).setBufferSizeInBytes(q10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(q10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new i50(build, q10Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new o10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new o10(e);
        }
    }

    public final n10 b(m10 m10Var) {
        e(m10Var);
        mr4 mr4Var = (mr4) m10Var.a;
        o00 o00Var = (o00) m10Var.b;
        j10 a = this.c.a(o00Var, mr4Var);
        n10 n10Var = new n10();
        byte b = 0;
        n10Var.d = (byte) 0;
        String str = mr4Var.t;
        int i = mr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(o00Var, mr4Var) != null : i == 2) {
            b = 2;
        }
        n10Var.d = b;
        boolean z = a.a;
        n10Var.a = z;
        boolean z2 = a.b;
        n10Var.b = z2;
        boolean z3 = a.c;
        n10Var.c = z3;
        if (!z && (z2 || z3)) {
            xob.c("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        n10 n10Var2 = new n10();
        n10Var2.a = n10Var.a;
        n10Var2.b = n10Var.b;
        n10Var2.c = n10Var.c;
        n10Var2.d = n10Var.d;
        return n10Var2;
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
    public final q10 c(m10 m10Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        mr4 mr4Var = (mr4) m10Var.a;
        boolean z4 = m10Var.d;
        o00 o00Var = (o00) m10Var.b;
        e(m10Var);
        String str = mr4Var.t;
        int i4 = mr4Var.O;
        int i5 = mr4Var.N;
        int i6 = mr4Var.P;
        int i7 = mr4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            q4f.f(wjc.N(i7));
            if (i4 == -1) {
                i4 = wjc.t(i5);
            }
            i = wjc.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            j10 a = z4 ? this.c.a(o00Var, mr4Var) : j10.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = uk7.c(str, mr4Var.l);
                if (i4 == -1) {
                    i4 = wjc.t(i5);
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
                i2 = mr4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                q4f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = kye.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = fte.b(i7);
                    q4f.p(b2 != -2147483647);
                    b = kye.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        ab8.i();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = gye.b(i2, 8);
                    } else {
                        int b3 = fte.b(i7);
                        q4f.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = kye.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                p10 p10Var = new p10();
                o00 o00Var2 = o00.i;
                p10Var.i = -1;
                p10Var.b = i6;
                p10Var.c = i4;
                p10Var.a = i7;
                p10Var.f = max;
                p10Var.h = m10Var.e;
                p10Var.g = o00Var;
                boolean z5 = z3;
                p10Var.e = c != z5 ? z5 : false;
                p10Var.d = m10Var.g;
                p10Var.j = z2;
                p10Var.k = z;
                p10Var.i = m10Var.f;
                return new q10(p10Var);
            }
            Pair c3 = this.g.c(o00Var, mr4Var);
            if (c3 == null) {
                throw new l10("Unable to configure passthrough for: " + mr4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = mr4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        q4f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        p10 p10Var2 = new p10();
        o00 o00Var22 = o00.i;
        p10Var2.i = -1;
        p10Var2.b = i6;
        p10Var2.c = i4;
        p10Var2.a = i7;
        p10Var2.f = max2;
        p10Var2.h = m10Var.e;
        p10Var2.g = o00Var;
        boolean z52 = z3;
        p10Var2.e = c != z52 ? z52 : false;
        p10Var2.d = m10Var.g;
        p10Var2.j = z2;
        p10Var2.k = z;
        p10Var2.i = m10Var.f;
        return new q10(p10Var2);
    }

    public final void d() {
        sva svaVar;
        nc6 nc6Var = this.e;
        if (nc6Var != null) {
            nc6Var.d();
        }
        u00 u00Var = this.h;
        if (u00Var != null) {
            Context context = (Context) u00Var.b;
            if (u00Var.a) {
                u00Var.r = null;
                h10.e(context).unregisterAudioDeviceCallback((s00) u00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (svaVar = (sva) u00Var.n) != null) {
                    svaVar.e();
                    u00Var.n = null;
                }
                context.unregisterReceiver((ik) u00Var.f);
                t00 t00Var = (t00) u00Var.h;
                if (t00Var != null) {
                    t00Var.a.unregisterContentObserver(t00Var);
                }
                u00Var.a = false;
            }
        }
    }

    public final void e(m10 m10Var) {
        r00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) m10Var.c;
        o00 o00Var = (o00) m10Var.b;
        f();
        u00 u00Var = this.h;
        if (u00Var == null) {
            Context context = this.a;
            if (context != null) {
                u00 u00Var2 = new u00(context, new m0(this, (byte) 24), o00Var, audioDeviceInfo);
                this.h = u00Var2;
                Handler handler = (Handler) u00Var2.d;
                Context context2 = (Context) u00Var2.b;
                if (u00Var2.a) {
                    b = (r00) u00Var2.r;
                    b.getClass();
                } else {
                    u00Var2.a = true;
                    t00 t00Var = (t00) u00Var2.h;
                    if (t00Var != null) {
                        t00Var.a.registerContentObserver(t00Var.b, false, t00Var);
                    }
                    h10.e(context2).registerAudioDeviceCallback((s00) u00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((sva) u00Var2.n) == null) {
                        u00Var2.n = new sva(context2, new f00(u00Var2, (byte) 3), Boolean.valueOf(wjc.Q(context2)));
                    }
                    b = r00.b(context2, context2.registerReceiver((ik) u00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (o00) u00Var2.w, (AudioDeviceInfo) u00Var2.s, u00Var2.m());
                    u00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) u00Var.s)) {
                u00Var.s = audioDeviceInfo;
                Context context3 = (Context) u00Var.b;
                o00 o00Var2 = (o00) u00Var.w;
                List m = u00Var.m();
                yf9 yf9Var = r00.e;
                u00Var.n(r00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var2, audioDeviceInfo, m));
            }
            u00 u00Var3 = this.h;
            if (!Objects.equals(o00Var, (o00) u00Var3.w)) {
                u00Var3.w = o00Var;
                Context context4 = (Context) u00Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) u00Var3.s;
                List m2 = u00Var3.m();
                yf9 yf9Var2 = r00.e;
                u00Var3.n(r00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, audioDeviceInfo2, m2));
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
            xob.c(t7f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
