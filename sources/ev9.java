// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv9 b;

    public /* synthetic */ ev9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = xv9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !cw9.e()) {
                    cw9.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = xv9Var.x;
                if (!xv9Var.u0 && !xv9Var.J0) {
                    if (ae2.w(14, xv9Var.d)) {
                        textView.setText(gl.T2(ve6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = xv9Var.d;
                        textView.setText(ve6.a0(null, null, 2131747885, chat != null ? chat.title : ""));
                    }
                    xv9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    yo8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!xv9Var.J0) {
                    gl.e3(xv9Var.N0, 2000L);
                    if (xv9Var.u0 && !xv9Var.T && !xv9Var.I0 && xv9Var.s0 && mb6.e(512) && (bitmap = xv9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = xv9.b(0, bitmap);
                        int b3 = xv9.b(2, bitmap);
                        bitmap.recycle();
                        int i = xv9Var.z0;
                        int i2 = xv9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            xv9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            xv9Var.C0 = i2;
                            xv9Var.D0 = b2;
                            xv9Var.E0 = b3;
                            xv9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                xv9Var.q();
                break;
            case 5:
                xv9Var.dismiss();
                break;
            case 6:
                xv9Var.a0 = false;
                xv9Var.k(!xv9Var.n0, true);
                break;
            case 7:
                if (!xv9Var.K.I) {
                    xv9Var.k(false, true);
                    break;
                } else {
                    xv9Var.j();
                    break;
                }
            default:
                xv9 xv9Var2 = xv9.Q0;
                xv9Var.u();
                break;
        }
    }
}
