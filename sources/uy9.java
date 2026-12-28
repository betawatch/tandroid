// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz9 b;

    public /* synthetic */ uy9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.e();
                break;
            case 1:
                kz9Var.q();
                break;
            case 2:
                kz9Var.d0 = false;
                kz9Var.k(!kz9Var.q0, true);
                break;
            case 3:
                kz9Var.dismiss();
                break;
            case 4:
                if (!kz9Var.N.L) {
                    kz9Var.k(false, true);
                    break;
                } else {
                    kz9Var.j();
                    break;
                }
            case 5:
                LaunchActivity launchActivity = kz9Var.a;
                Typeface typeface = nm.a;
                if (Settings.canDrawOverlays(launchActivity) && !oz9.e()) {
                    oz9.f(launchActivity);
                    break;
                }
                break;
            case 6:
                TextView textView = kz9Var.x;
                if (!kz9Var.x0 && !kz9Var.M0) {
                    if (pe2.w(14, kz9Var.d)) {
                        textView.setText(nm.X2(ki6.M0(2131747732, null)));
                    } else {
                        tub tubVar = kz9Var.d;
                        textView.setText(ki6.a0(null, null, 2131747731, tubVar != null ? tubVar.title : ""));
                    }
                    kz9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    vs8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 7:
                if (!kz9Var.M0) {
                    nm.i3(kz9Var.Q0, 2000L);
                    if (kz9Var.x0 && !kz9Var.W && !kz9Var.L0 && kz9Var.v0 && crh.e(512) && (bitmap = kz9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = kz9.b(0, bitmap);
                        int b3 = kz9.b(2, bitmap);
                        bitmap.recycle();
                        int i = kz9Var.C0;
                        int i2 = kz9Var.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            kz9Var.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            kz9Var.F0 = i2;
                            kz9Var.G0 = b2;
                            kz9Var.H0 = b3;
                            kz9Var.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            default:
                kz9 kz9Var2 = kz9.T0;
                kz9Var.u();
                break;
        }
    }
}
