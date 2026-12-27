// default package

import android.app.NotificationChannel;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ns7 implements p5e, ux5, CallAudioDevice.SamplesCallback, io0, ve, vj3, e4b, f4b, hb8, rz5, k58 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ns7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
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

    @Override // hb8
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return an.r1("fonts/rmedium.ttf");
            case 23:
                return an.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return an.r1("fonts/rcondensedbold.ttf");
            case 26:
                return an.r1("fonts/rmono.ttf");
            default:
                return an.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // p5e
    public final Object apply(Object obj) {
        ss7 ss7Var = (ss7) obj;
        ss7Var.getClass();
        gd9 gd9Var = xc9.a;
        gd9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gd9Var.a(ss7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // f4b
    public final void b(Object obj, float f) {
        y98 y98Var = (y98) obj;
        switch (this.a) {
            case 16:
                y98Var.f = f;
                if (!y98Var.H || y98Var.J) {
                    y98Var.c.setStrokeWidth(an.V1(y98Var.w, y98Var.x, f));
                    y98Var.f();
                }
                y98Var.invalidate();
                break;
            case 17:
            default:
                y98Var.s = f;
                y98Var.f();
                break;
            case 18:
                y98Var.n = f;
                if (!y98Var.H || y98Var.J) {
                    y98Var.f();
                }
                y98Var.invalidate();
                break;
        }
    }

    @Override // k58
    public final String c(int i) {
        return i == 0 ? oo6.M0(2131753753, null) : i == 1 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G(1, "Minutes", new Object[0])) : i == 2 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G(5, "Minutes", new Object[0])) : i == 3 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G(1, "Hours", new Object[0])) : i == 4 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // ux5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        boolean e = gl6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return d0g.n(f, fqd.u0(fqd.X5, bqdVar), fqd.u0(fqd.Il, bqdVar));
    }

    @Override // e4b
    public final float get(Object obj) {
        y98 y98Var = (y98) obj;
        switch (this.a) {
            case 15:
                return y98Var.f;
            case 16:
            default:
                return y98Var.s;
            case 17:
                return y98Var.n;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 12:
                dfVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new bwe());
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qi9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // vj3
    public final void g(kd9 kd9Var) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
