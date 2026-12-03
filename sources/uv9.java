// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;

    public /* synthetic */ uv9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = nw9Var.a;
                Typeface typeface = ol.a;
                if (Settings.canDrawOverlays(launchActivity) && !sw9.e()) {
                    sw9.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = nw9Var.x;
                if (!nw9Var.u0 && !nw9Var.J0) {
                    if (ne2.w(14, nw9Var.d)) {
                        textView.setText(ol.T2(of6.M0(2131747881, null)));
                    } else {
                        TLRPC.Chat chat = nw9Var.d;
                        textView.setText(of6.a0(null, null, 2131747880, chat != null ? chat.title : ""));
                    }
                    nw9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    np8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!nw9Var.J0) {
                    ol.e3(nw9Var.N0, 2000L);
                    if (nw9Var.u0 && !nw9Var.T && !nw9Var.I0 && nw9Var.s0 && fc6.e(512) && (bitmap = nw9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = nw9.b(0, bitmap);
                        int b3 = nw9.b(2, bitmap);
                        bitmap.recycle();
                        int i = nw9Var.z0;
                        int i2 = nw9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            nw9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            nw9Var.C0 = i2;
                            nw9Var.D0 = b2;
                            nw9Var.E0 = b3;
                            nw9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                nw9Var.q();
                break;
            case 5:
                nw9Var.dismiss();
                break;
            case 6:
                nw9Var.a0 = false;
                nw9Var.k(!nw9Var.n0, true);
                break;
            case 7:
                if (!nw9Var.K.I) {
                    nw9Var.k(false, true);
                    break;
                } else {
                    nw9Var.j();
                    break;
                }
            default:
                nw9 nw9Var2 = nw9.Q0;
                nw9Var.u();
                break;
        }
    }
}
