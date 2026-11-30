// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu9 b;

    public /* synthetic */ cu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = vu9Var.a;
                Typeface typeface = hl.a;
                if (Settings.canDrawOverlays(launchActivity) && !av9.d()) {
                    av9.e(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = vu9Var.x;
                if (!vu9Var.u0 && !vu9Var.J0) {
                    if (gd2.w(14, vu9Var.d)) {
                        textView.setText(hl.T2(xd6.M0(2131747886, null)));
                    } else {
                        TLRPC.Chat chat = vu9Var.d;
                        textView.setText(xd6.a0(null, null, 2131747885, chat != null ? chat.title : ""));
                    }
                    vu9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    tn8.s(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!vu9Var.J0) {
                    hl.e3(vu9Var.N0, 2000L);
                    if (vu9Var.u0 && !vu9Var.T && !vu9Var.I0 && vu9Var.s0 && oa6.e(512) && (bitmap = vu9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = vu9.b(0, bitmap);
                        int b3 = vu9.b(2, bitmap);
                        bitmap.recycle();
                        int i = vu9Var.z0;
                        int i2 = vu9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            vu9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            vu9Var.C0 = i2;
                            vu9Var.D0 = b2;
                            vu9Var.E0 = b3;
                            vu9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                vu9Var.q();
                break;
            case 5:
                vu9Var.dismiss();
                break;
            case 6:
                vu9Var.a0 = false;
                vu9Var.k(!vu9Var.n0, true);
                break;
            case 7:
                if (!vu9Var.K.I) {
                    vu9Var.k(false, true);
                    break;
                } else {
                    vu9Var.j();
                    break;
                }
            default:
                vu9 vu9Var2 = vu9.Q0;
                vu9Var.u();
                break;
        }
    }
}
