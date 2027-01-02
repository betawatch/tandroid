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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j60 implements o20 {
    public static final fdb k = wbi.a(new i60(0));
    public final Context a;
    public final hjh b;
    public final u93 c;
    public final yhg d;
    public m96 e;
    public peb f;
    public k10 g;
    public n10 h;
    public Looper i;
    public Context j;

    public j60(m7g m7gVar) {
        Context context = (Context) m7gVar.b;
        this.a = context;
        u93 u93Var = (u93) m7gVar.c;
        u93Var.getClass();
        this.c = u93Var;
        this.b = (hjh) m7gVar.d;
        this.g = (k10) m7gVar.e;
        this.d = context == null ? null : new yhg(this, (byte) 8);
        this.f = peb.a;
    }

    public final h60 a(n20 n20Var) {
        Context context;
        Context context2;
        try {
            int i = n20Var.h;
            int i2 = n20Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(n20Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : n20Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(n20Var.b).setChannelMask(n20Var.c).setEncoding(n20Var.a).build()).setTransferMode(1).setBufferSizeInBytes(n20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(n20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new h60(build, n20Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new l20();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new l20(e);
        }
    }

    public final k20 b(j20 j20Var) {
        e(j20Var);
        wo4 wo4Var = (wo4) j20Var.a;
        h10 h10Var = (h10) j20Var.b;
        g20 a = this.c.a(h10Var, wo4Var);
        k20 k20Var = new k20();
        byte b = 0;
        k20Var.d = (byte) 0;
        String str = wo4Var.t;
        int i = wo4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(h10Var, wo4Var) != null : i == 2) {
            b = 2;
        }
        k20Var.d = b;
        boolean z = a.a;
        k20Var.a = z;
        boolean z2 = a.b;
        k20Var.b = z2;
        boolean z3 = a.c;
        k20Var.c = z3;
        if (!z && (z2 || z3)) {
            fce.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        k20 k20Var2 = new k20();
        k20Var2.a = k20Var.a;
        k20Var2.b = k20Var.b;
        k20Var2.c = k20Var.c;
        k20Var2.d = k20Var.d;
        return k20Var2;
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
    public final n20 c(j20 j20Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        wo4 wo4Var = (wo4) j20Var.a;
        boolean z4 = j20Var.d;
        h10 h10Var = (h10) j20Var.b;
        e(j20Var);
        String str = wo4Var.t;
        int i4 = wo4Var.O;
        int i5 = wo4Var.N;
        int i6 = wo4Var.P;
        int i7 = wo4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            d7i.f(ojf.P(i7));
            if (i4 == -1) {
                i4 = ojf.v(i5);
            }
            i = ojf.w(i7) * i5;
            z = false;
            c = 0;
        } else {
            g20 a = z4 ? this.c.a(h10Var, wo4Var) : g20.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = ch7.c(str, wo4Var.l);
                if (i4 == -1) {
                    i4 = ojf.v(i5);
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
                i2 = wo4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                d7i.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = k1i.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = swh.b(i7);
                    d7i.q(b2 != -2147483647);
                    b = k1i.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        r28.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = e1i.a(i2, 8);
                    } else {
                        int b3 = swh.b(i7);
                        d7i.q(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = k1i.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                m20 m20Var = new m20();
                h10 h10Var2 = h10.i;
                m20Var.i = -1;
                m20Var.b = i6;
                m20Var.c = i4;
                m20Var.a = i7;
                m20Var.f = max;
                m20Var.h = j20Var.e;
                m20Var.g = h10Var;
                boolean z5 = z3;
                m20Var.e = c != z5 ? z5 : false;
                m20Var.d = j20Var.g;
                m20Var.j = z2;
                m20Var.k = z;
                m20Var.i = j20Var.f;
                return new n20(m20Var);
            }
            Pair c3 = this.g.c(h10Var, wo4Var);
            if (c3 == null) {
                throw new i20("Unable to configure passthrough for: " + wo4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = wo4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        d7i.q(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        m20 m20Var2 = new m20();
        h10 h10Var22 = h10.i;
        m20Var2.i = -1;
        m20Var2.b = i6;
        m20Var2.c = i4;
        m20Var2.a = i7;
        m20Var2.f = max2;
        m20Var2.h = j20Var.e;
        m20Var2.g = h10Var;
        boolean z52 = z3;
        m20Var2.e = c != z52 ? z52 : false;
        m20Var2.d = j20Var.g;
        m20Var2.j = z2;
        m20Var2.k = z;
        m20Var2.i = j20Var.f;
        return new n20(m20Var2);
    }

    public final void d() {
        vma vmaVar;
        m96 m96Var = this.e;
        if (m96Var != null) {
            m96Var.d();
        }
        n10 n10Var = this.h;
        if (n10Var != null) {
            Context context = (Context) n10Var.b;
            if (n10Var.a) {
                n10Var.r = null;
                e20.e(context).unregisterAudioDeviceCallback((l10) n10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (vmaVar = (vma) n10Var.n) != null) {
                    vmaVar.e();
                    n10Var.n = null;
                }
                context.unregisterReceiver((il) n10Var.f);
                m10 m10Var = (m10) n10Var.h;
                if (m10Var != null) {
                    m10Var.a.unregisterContentObserver(m10Var);
                }
                n10Var.a = false;
            }
        }
    }

    public final void e(j20 j20Var) {
        k10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) j20Var.c;
        h10 h10Var = (h10) j20Var.b;
        f();
        n10 n10Var = this.h;
        if (n10Var == null) {
            Context context = this.a;
            if (context != null) {
                n10 n10Var2 = new n10(context, new l0(this, (byte) 26), h10Var, audioDeviceInfo);
                this.h = n10Var2;
                Handler handler = (Handler) n10Var2.d;
                Context context2 = (Context) n10Var2.b;
                if (n10Var2.a) {
                    b = (k10) n10Var2.r;
                    b.getClass();
                } else {
                    n10Var2.a = true;
                    m10 m10Var = (m10) n10Var2.h;
                    if (m10Var != null) {
                        m10Var.a.registerContentObserver(m10Var.b, false, m10Var);
                    }
                    e20.e(context2).registerAudioDeviceCallback((l10) n10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((vma) n10Var2.n) == null) {
                        n10Var2.n = new vma(context2, new lz(n10Var2, (byte) 6), Boolean.valueOf(ojf.T(context2)));
                    }
                    b = k10.b(context2, context2.registerReceiver((il) n10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (h10) n10Var2.w, (AudioDeviceInfo) n10Var2.s, n10Var2.o());
                    n10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) n10Var.s)) {
                n10Var.s = audioDeviceInfo;
                Context context3 = (Context) n10Var.b;
                h10 h10Var2 = (h10) n10Var.w;
                List o = n10Var.o();
                da9 da9Var = k10.e;
                n10Var.p(k10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), h10Var2, audioDeviceInfo, o));
            }
            n10 n10Var3 = this.h;
            if (!Objects.equals(h10Var, (h10) n10Var3.w)) {
                n10Var3.w = h10Var;
                Context context4 = (Context) n10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) n10Var3.s;
                List o2 = n10Var3.o();
                da9 da9Var2 = k10.e;
                n10Var3.p(k10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), h10Var, audioDeviceInfo2, o2));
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
            fce.b(nbi.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
