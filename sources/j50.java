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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class j50 implements q10 {
    public static final ilb k = j6f.a(new i50((byte) 0));
    public final Context a;
    public final xk7 b;
    public final ec3 c;
    public final if9 d;
    public cc6 e;
    public rmb f;
    public q00 g;
    public t00 h;
    public Looper i;
    public Context j;

    public j50(d5d d5dVar) {
        Context context = (Context) d5dVar.b;
        this.a = context;
        ec3 ec3Var = (ec3) d5dVar.c;
        ec3Var.getClass();
        this.c = ec3Var;
        this.b = (xk7) d5dVar.d;
        this.g = (q00) d5dVar.e;
        this.d = context == null ? null : new if9(this, (byte) 7);
        this.f = rmb.a;
    }

    public final h50 a(p10 p10Var) {
        Context context;
        Context context2;
        try {
            int i = p10Var.h;
            int i2 = p10Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(p10Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : p10Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(p10Var.b).setChannelMask(p10Var.c).setEncoding(p10Var.a).build()).setTransferMode(1).setBufferSizeInBytes(p10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(p10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new h50(build, p10Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new n10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new n10(e);
        }
    }

    public final m10 b(l10 l10Var) {
        e(l10Var);
        dr4 dr4Var = (dr4) l10Var.a;
        n00 n00Var = (n00) l10Var.b;
        i10 a = this.c.a(n00Var, dr4Var);
        m10 m10Var = new m10();
        byte b = 0;
        m10Var.d = (byte) 0;
        String str = dr4Var.t;
        int i = dr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(n00Var, dr4Var) != null : i == 2) {
            b = 2;
        }
        m10Var.d = b;
        boolean z = a.a;
        m10Var.a = z;
        boolean z2 = a.b;
        m10Var.b = z2;
        boolean z3 = a.c;
        m10Var.c = z3;
        if (!z && (z2 || z3)) {
            knb.g("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        m10 m10Var2 = new m10();
        m10Var2.a = m10Var.a;
        m10Var2.b = m10Var.b;
        m10Var2.c = m10Var.c;
        m10Var2.d = m10Var.d;
        return m10Var2;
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
    public final p10 c(l10 l10Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        dr4 dr4Var = (dr4) l10Var.a;
        boolean z4 = l10Var.d;
        n00 n00Var = (n00) l10Var.b;
        e(l10Var);
        String str = dr4Var.t;
        int i4 = dr4Var.O;
        int i5 = dr4Var.N;
        int i6 = dr4Var.P;
        int i7 = dr4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            w2f.f(hic.N(i7));
            if (i4 == -1) {
                i4 = hic.t(i5);
            }
            i = hic.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            i10 a = z4 ? this.c.a(n00Var, dr4Var) : i10.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = jk7.c(str, dr4Var.l);
                if (i4 == -1) {
                    i4 = hic.t(i5);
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
                i2 = dr4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                w2f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = uwe.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = qre.b(i7);
                    w2f.p(b2 != -2147483647);
                    b = uwe.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        zf8.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = qwe.b(i2, 8);
                    } else {
                        int b3 = qre.b(i7);
                        w2f.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = uwe.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                o10 o10Var = new o10();
                n00 n00Var2 = n00.i;
                o10Var.i = -1;
                o10Var.b = i6;
                o10Var.c = i4;
                o10Var.a = i7;
                o10Var.f = max;
                o10Var.h = l10Var.e;
                o10Var.g = n00Var;
                boolean z5 = z3;
                o10Var.e = c != z5 ? z5 : false;
                o10Var.d = l10Var.g;
                o10Var.j = z2;
                o10Var.k = z;
                o10Var.i = l10Var.f;
                return new p10(o10Var);
            }
            Pair c3 = this.g.c(n00Var, dr4Var);
            if (c3 == null) {
                throw new k10("Unable to configure passthrough for: " + dr4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = dr4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        w2f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        o10 o10Var2 = new o10();
        n00 n00Var22 = n00.i;
        o10Var2.i = -1;
        o10Var2.b = i6;
        o10Var2.c = i4;
        o10Var2.a = i7;
        o10Var2.f = max2;
        o10Var2.h = l10Var.e;
        o10Var2.g = n00Var;
        boolean z52 = z3;
        o10Var2.e = c != z52 ? z52 : false;
        o10Var2.d = l10Var.g;
        o10Var2.j = z2;
        o10Var2.k = z;
        o10Var2.i = l10Var.f;
        return new p10(o10Var2);
    }

    public final void d() {
        fua fuaVar;
        cc6 cc6Var = this.e;
        if (cc6Var != null) {
            cc6Var.d();
        }
        t00 t00Var = this.h;
        if (t00Var != null) {
            Context context = (Context) t00Var.b;
            if (t00Var.a) {
                t00Var.r = null;
                g10.e(context).unregisterAudioDeviceCallback((r00) t00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (fuaVar = (fua) t00Var.n) != null) {
                    fuaVar.e();
                    t00Var.n = null;
                }
                context.unregisterReceiver((hk) t00Var.f);
                s00 s00Var = (s00) t00Var.h;
                if (s00Var != null) {
                    s00Var.a.unregisterContentObserver(s00Var);
                }
                t00Var.a = false;
            }
        }
    }

    public final void e(l10 l10Var) {
        q00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) l10Var.c;
        n00 n00Var = (n00) l10Var.b;
        f();
        t00 t00Var = this.h;
        if (t00Var == null) {
            Context context = this.a;
            if (context != null) {
                t00 t00Var2 = new t00(context, new m0(this, (byte) 24), n00Var, audioDeviceInfo);
                this.h = t00Var2;
                Handler handler = (Handler) t00Var2.d;
                Context context2 = (Context) t00Var2.b;
                if (t00Var2.a) {
                    b = (q00) t00Var2.r;
                    b.getClass();
                } else {
                    t00Var2.a = true;
                    s00 s00Var = (s00) t00Var2.h;
                    if (s00Var != null) {
                        s00Var.a.registerContentObserver(s00Var.b, false, s00Var);
                    }
                    g10.e(context2).registerAudioDeviceCallback((r00) t00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((fua) t00Var2.n) == null) {
                        t00Var2.n = new fua(context2, new e00(t00Var2, (byte) 3), Boolean.valueOf(hic.Q(context2)));
                    }
                    b = q00.b(context2, context2.registerReceiver((hk) t00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (n00) t00Var2.w, (AudioDeviceInfo) t00Var2.s, t00Var2.m());
                    t00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) t00Var.s)) {
                t00Var.s = audioDeviceInfo;
                Context context3 = (Context) t00Var.b;
                n00 n00Var2 = (n00) t00Var.w;
                List m = t00Var.m();
                te9 te9Var = q00.e;
                t00Var.n(q00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n00Var2, audioDeviceInfo, m));
            }
            t00 t00Var3 = this.h;
            if (!Objects.equals(n00Var, (n00) t00Var3.w)) {
                t00Var3.w = n00Var;
                Context context4 = (Context) t00Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) t00Var3.s;
                List m2 = t00Var3.m();
                te9 te9Var2 = q00.e;
                t00Var3.n(q00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n00Var, audioDeviceInfo2, m2));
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
            knb.g(b6f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
