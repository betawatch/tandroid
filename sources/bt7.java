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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class bt7 implements b7e, wx5, CallAudioDevice.SamplesCallback, io0, ve, wj3, d5b, e5b, hc8, tz5, y58 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bt7(byte b) {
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

    @Override // hc8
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

    @Override // b7e
    public final Object apply(Object obj) {
        gt7 gt7Var = (gt7) obj;
        gt7Var.getClass();
        ge9 ge9Var = xd9.a;
        ge9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ge9Var.a(gt7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // e5b
    public final void b(Object obj, float f) {
        wa8 wa8Var = (wa8) obj;
        switch (this.a) {
            case 16:
                wa8Var.f = f;
                if (!wa8Var.H || wa8Var.J) {
                    wa8Var.c.setStrokeWidth(an.V1(wa8Var.w, wa8Var.x, f));
                    wa8Var.f();
                }
                wa8Var.invalidate();
                break;
            case 17:
            default:
                wa8Var.s = f;
                wa8Var.f();
                break;
            case 18:
                wa8Var.n = f;
                if (!wa8Var.H || wa8Var.J) {
                    wa8Var.f();
                }
                wa8Var.invalidate();
                break;
        }
    }

    @Override // y58
    public final String c(int i) {
        return i == 0 ? qo6.M0(2131753753, null) : i == 1 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(1, "Minutes", new Object[0])) : i == 2 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(5, "Minutes", new Object[0])) : i == 3 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(1, "Hours", new Object[0])) : i == 4 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // wx5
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
    public final int f(krd krdVar, boolean z) {
        boolean e = il6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return r1g.n(f, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
    }

    @Override // d5b
    public final float get(Object obj) {
        wa8 wa8Var = (wa8) obj;
        switch (this.a) {
            case 15:
                return wa8Var.f;
            case 16:
            default:
                return wa8Var.s;
            case 17:
                return wa8Var.n;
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
                    T.presentFragment(new pxe());
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qj9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // wj3
    public final void g(ke9 ke9Var) {
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
