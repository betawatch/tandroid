// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class by9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;

    public /* synthetic */ by9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = uy9Var.a;
                Typeface typeface = am.a;
                if (Settings.canDrawOverlays(launchActivity) && !yy9.d()) {
                    yy9.g(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = uy9Var.x;
                if (!uy9Var.u0 && !uy9Var.J0) {
                    if (ve2.w(14, uy9Var.d)) {
                        textView.setText(am.V2(jh6.M0(2131747825, null)));
                    } else {
                        TLRPC.Chat chat = uy9Var.d;
                        textView.setText(jh6.a0(null, null, 2131747824, chat != null ? chat.title : ""));
                    }
                    uy9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    zr8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!uy9Var.J0) {
                    am.g3(uy9Var.N0, 2000L);
                    if (uy9Var.u0 && !uy9Var.T && !uy9Var.I0 && uy9Var.s0 && ae6.e(512) && (bitmap = uy9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = uy9.b(0, bitmap);
                        int b3 = uy9.b(2, bitmap);
                        bitmap.recycle();
                        int i = uy9Var.z0;
                        int i2 = uy9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            uy9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            uy9Var.C0 = i2;
                            uy9Var.D0 = b2;
                            uy9Var.E0 = b3;
                            uy9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                uy9Var.q();
                break;
            case 5:
                uy9Var.dismiss();
                break;
            case 6:
                uy9Var.a0 = false;
                uy9Var.k(!uy9Var.n0, true);
                break;
            case 7:
                if (!uy9Var.K.I) {
                    uy9Var.k(false, true);
                    break;
                } else {
                    uy9Var.j();
                    break;
                }
            default:
                uy9 uy9Var2 = uy9.Q0;
                uy9Var.u();
                break;
        }
    }
}
