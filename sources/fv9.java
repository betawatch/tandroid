// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ fv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = yv9Var.a;
                Typeface typeface = gl.a;
                if (Settings.canDrawOverlays(launchActivity) && !dw9.e()) {
                    dw9.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = yv9Var.x;
                if (!yv9Var.u0 && !yv9Var.J0) {
                    if (ae2.w(14, yv9Var.d)) {
                        textView.setText(gl.T2(ue6.M0(2131747881, null)));
                    } else {
                        TLRPC.Chat chat = yv9Var.d;
                        textView.setText(ue6.a0(null, null, 2131747880, chat != null ? chat.title : ""));
                    }
                    yv9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    zo8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!yv9Var.J0) {
                    gl.e3(yv9Var.N0, 2000L);
                    if (yv9Var.u0 && !yv9Var.T && !yv9Var.I0 && yv9Var.s0 && mb6.e(512) && (bitmap = yv9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = yv9.b(0, bitmap);
                        int b3 = yv9.b(2, bitmap);
                        bitmap.recycle();
                        int i = yv9Var.z0;
                        int i2 = yv9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            yv9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            yv9Var.C0 = i2;
                            yv9Var.D0 = b2;
                            yv9Var.E0 = b3;
                            yv9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                yv9Var.q();
                break;
            case 5:
                yv9Var.dismiss();
                break;
            case 6:
                yv9Var.a0 = false;
                yv9Var.k(!yv9Var.n0, true);
                break;
            case 7:
                if (!yv9Var.K.I) {
                    yv9Var.k(false, true);
                    break;
                } else {
                    yv9Var.j();
                    break;
                }
            default:
                yv9 yv9Var2 = yv9.Q0;
                yv9Var.u();
                break;
        }
    }
}
