// default package

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class dn7 implements g1f, js5, CallAudioDevice.SamplesCallback, mn0, re, ch3, wva, xva, g68, fu5, yz7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dn7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel f(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font h(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ void i(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void j(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ic9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // g68
    public final Typeface a() {
        switch (this.a) {
            case 21:
                return nm.r1("fonts/rmedium.ttf");
            case 22:
                return nm.r1("fonts/rmediumitalic.ttf");
            case 23:
                return Typeface.create("serif", 1);
            case 24:
                return nm.r1("fonts/rcondensedbold.ttf");
            case 25:
                return nm.r1("fonts/rmono.ttf");
            default:
                return nm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // g1f
    public final Object apply(Object obj) {
        in7 in7Var = (in7) obj;
        in7Var.getClass();
        b79 b79Var = s69.a;
        b79Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b79Var.b(in7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // yz7
    public final String b(int i) {
        return i == 0 ? fj6.M0(2131753753, null) : i == 1 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(1, "Minutes", new Object[0])) : i == 2 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(5, "Minutes", new Object[0])) : i == 3 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(1, "Hours", new Object[0])) : i == 4 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // xva
    public final void c(Object obj, float f) {
        w48 w48Var = (w48) obj;
        switch (this.a) {
            case 15:
                w48Var.f = f;
                if (!w48Var.H || w48Var.J) {
                    w48Var.c.setStrokeWidth(nm.V1(w48Var.w, w48Var.x, f));
                    w48Var.f();
                }
                w48Var.invalidate();
                break;
            case 16:
            default:
                w48Var.s = f;
                w48Var.f();
                break;
            case 17:
                w48Var.n = f;
                if (!w48Var.H || w48Var.J) {
                    w48Var.f();
                }
                w48Var.invalidate();
                break;
        }
    }

    @Override // js5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        switch (this.a) {
            case 5:
                boolean e = tuh.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return awg.n(f, yle.u0(yle.X5, uleVar), yle.u0(yle.Il, uleVar));
            default:
                Bitmap bitmap = p99.a;
                return (((int) zt6.d(wig.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override // wva
    public final float get(Object obj) {
        w48 w48Var = (w48) obj;
        switch (this.a) {
            case 14:
                return w48Var.f;
            case 15:
            default:
                return w48Var.s;
            case 16:
                return w48Var.n;
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 11:
                zeVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wrf());
                    break;
                }
                break;
        }
    }

    @Override // ch3
    public final void g(f79 f79Var) {
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
