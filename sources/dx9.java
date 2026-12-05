// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx9 b;

    public /* synthetic */ dx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = wx9Var.a;
                Typeface typeface = pl.a;
                if (Settings.canDrawOverlays(launchActivity) && !by9.e()) {
                    by9.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = wx9Var.x;
                if (!wx9Var.u0 && !wx9Var.J0) {
                    if (ne2.w(14, wx9Var.d)) {
                        textView.setText(pl.U2(ag6.M0(2131747841, null)));
                    } else {
                        TLRPC.Chat chat = wx9Var.d;
                        textView.setText(ag6.a0(null, null, 2131747840, chat != null ? chat.title : ""));
                    }
                    wx9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    xq8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!wx9Var.J0) {
                    pl.f3(wx9Var.N0, 2000L);
                    if (wx9Var.u0 && !wx9Var.T && !wx9Var.I0 && wx9Var.s0 && rc6.e(512) && (bitmap = wx9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = wx9.b(0, bitmap);
                        int b3 = wx9.b(2, bitmap);
                        bitmap.recycle();
                        int i = wx9Var.z0;
                        int i2 = wx9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            wx9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            wx9Var.C0 = i2;
                            wx9Var.D0 = b2;
                            wx9Var.E0 = b3;
                            wx9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                wx9Var.q();
                break;
            case 5:
                wx9Var.dismiss();
                break;
            case 6:
                wx9Var.a0 = false;
                wx9Var.k(!wx9Var.n0, true);
                break;
            case 7:
                if (!wx9Var.K.I) {
                    wx9Var.k(false, true);
                    break;
                } else {
                    wx9Var.j();
                    break;
                }
            default:
                wx9 wx9Var2 = wx9.Q0;
                wx9Var.u();
                break;
        }
    }
}
