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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ig7 implements r9f, en5, CallAudioDevice.SamplesCallback, dn0, te, he3, ika, jka, gz7, zo5, ct7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ig7(byte b) {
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

    public static /* synthetic */ void j(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // gz7
    public final Typeface a() {
        switch (this.a) {
            case 21:
                return pm.r1("fonts/rmedium.ttf");
            case 22:
                return pm.r1("fonts/rmediumitalic.ttf");
            case 23:
                return Typeface.create("serif", 1);
            case 24:
                return pm.r1("fonts/rcondensedbold.ttf");
            case 25:
                return pm.r1("fonts/rmono.ttf");
            default:
                return pm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // r9f
    public final Object apply(Object obj) {
        ng7 ng7Var = (ng7) obj;
        ng7Var.getClass();
        ky8 ky8Var = cy8.a;
        ky8Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ky8Var.b(ng7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // jka
    public final void b(Object obj, float f) {
        wx7 wx7Var = (wx7) obj;
        switch (this.a) {
            case 15:
                wx7Var.f = f;
                if (!wx7Var.H || wx7Var.J) {
                    wx7Var.c.setStrokeWidth(pm.V1(wx7Var.w, wx7Var.x, f));
                    wx7Var.f();
                }
                wx7Var.invalidate();
                break;
            case 16:
            default:
                wx7Var.s = f;
                wx7Var.f();
                break;
            case 17:
                wx7Var.n = f;
                if (!wx7Var.H || wx7Var.J) {
                    wx7Var.f();
                }
                wx7Var.invalidate();
                break;
        }
    }

    @Override // ct7
    public final String c(int i) {
        return i == 0 ? md6.M0(2131753753, null) : i == 1 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G(1, "Minutes", new Object[0])) : i == 2 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G(5, "Minutes", new Object[0])) : i == 3 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G(1, "Hours", new Object[0])) : i == 4 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // en5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        switch (this.a) {
            case 5:
                boolean e = a3i.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return n3h.n(f, eve.u0(eve.X5, aveVar), eve.u0(eve.Il, aveVar));
            default:
                Bitmap bitmap = w09.a;
                return (((int) tm6.f(hqg.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override // ika
    public final float get(Object obj) {
        wx7 wx7Var = (wx7) obj;
        switch (this.a) {
            case 14:
                return wx7Var.f;
            case 15:
            default:
                return wx7Var.s;
            case 16:
                return wx7Var.n;
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 11:
                bfVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new szf());
                    break;
                }
                break;
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        n39 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // he3
    public final void i(oy8 oy8Var) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
