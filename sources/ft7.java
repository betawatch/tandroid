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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft7 implements xnc, fy5, CallAudioDevice.SamplesCallback, mo0, we, fk3, k5b, l5b, lc8, b06, d68 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ft7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font f(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ void g(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void h(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // lc8
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return cn.r1("fonts/rmedium.ttf");
            case 23:
                return cn.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return cn.r1("fonts/rcondensedbold.ttf");
            case 26:
                return cn.r1("fonts/rmono.ttf");
            default:
                return cn.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // xnc
    public final Object apply(Object obj) {
        kt7 kt7Var = (kt7) obj;
        kt7Var.getClass();
        je9 je9Var = be9.a;
        je9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            je9Var.a(kt7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // l5b
    public final void b(Object obj, float f) {
        ab8 ab8Var = (ab8) obj;
        switch (this.a) {
            case 16:
                ab8Var.f = f;
                if (!ab8Var.H || ab8Var.J) {
                    ab8Var.c.setStrokeWidth(cn.V1(ab8Var.w, ab8Var.x, f));
                    ab8Var.f();
                }
                ab8Var.invalidate();
                break;
            case 17:
            default:
                ab8Var.s = f;
                ab8Var.f();
                break;
            case 18:
                ab8Var.n = f;
                if (!ab8Var.H || ab8Var.J) {
                    ab8Var.f();
                }
                ab8Var.invalidate();
                break;
        }
    }

    @Override // d68
    public final String c(int i) {
        return i == 0 ? xo6.M0(2131753753, null) : i == 1 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(1, "Minutes", new Object[0])) : i == 2 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(5, "Minutes", new Object[0])) : i == 3 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(1, "Hours", new Object[0])) : i == 4 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // fy5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // k5b
    public final float get(Object obj) {
        ab8 ab8Var = (ab8) obj;
        switch (this.a) {
            case 15:
                return ab8Var.f;
            case 16:
            default:
                return ab8Var.s;
            case 17:
                return ab8Var.n;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        boolean e = ol6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return fie.n(f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vj9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 12:
                efVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new ied());
                    break;
                }
                break;
        }
    }

    @Override // fk3
    public final void k(ne9 ne9Var) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
