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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tr7 implements tlc, yw5, CallAudioDevice.SamplesCallback, mn0, wd, aj3, o3b, p3b, xa8, uy5, o48 {
    public final /* synthetic */ byte a;

    public /* synthetic */ tr7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ void h(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void i(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // xa8
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return cm.q1("fonts/rmedium.ttf");
            case 23:
                return cm.q1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return cm.q1("fonts/rcondensedbold.ttf");
            case 26:
                return cm.q1("fonts/rmono.ttf");
            default:
                return cm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override // tlc
    public final Object apply(Object obj) {
        yr7 yr7Var = (yr7) obj;
        yr7Var.getClass();
        rc9 rc9Var = jc9.a;
        rc9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            rc9Var.b(yr7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // p3b
    public final void b(Object obj, float f) {
        l98 l98Var = (l98) obj;
        switch (this.a) {
            case 16:
                l98Var.f = f;
                if (!l98Var.H || l98Var.J) {
                    l98Var.c.setStrokeWidth(cm.U1(l98Var.w, l98Var.x, f));
                    l98Var.f();
                }
                l98Var.invalidate();
                break;
            case 17:
            default:
                l98Var.s = f;
                l98Var.f();
                break;
            case 18:
                l98Var.n = f;
                if (!l98Var.H || l98Var.J) {
                    l98Var.f();
                }
                l98Var.invalidate();
                break;
        }
    }

    @Override // o48
    public final String c(int i) {
        return i == 0 ? on6.M0(2131753785, null) : i == 1 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G(1, "Minutes", new Object[0])) : i == 2 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G(5, "Minutes", new Object[0])) : i == 3 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G(1, "Hours", new Object[0])) : i == 4 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // yw5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // o3b
    public final float get(Object obj) {
        l98 l98Var = (l98) obj;
        switch (this.a) {
            case 15:
                return l98Var.f;
            case 16:
            default:
                return l98Var.s;
            case 17:
                return l98Var.n;
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        boolean e = fk6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return pfe.m(f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 12:
                eeVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new vbd());
                    break;
                }
                break;
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bi9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // aj3
    public final void g(vc9 vc9Var) {
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
