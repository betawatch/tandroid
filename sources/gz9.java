// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz9 b;

    public /* synthetic */ gz9(zz9 zz9Var, byte b) {
        this.a = b;
        this.b = zz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        zz9 zz9Var = this.b;
        switch (b) {
            case 0:
                zz9Var.e();
                break;
            case 1:
                LaunchActivity launchActivity = zz9Var.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !d0a.c()) {
                    d0a.d(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = zz9Var.x;
                if (!zz9Var.u0 && !zz9Var.J0) {
                    if (bf2.w(14, zz9Var.d)) {
                        textView.setText(bm.V2(fi6.M0(2131747809, null)));
                    } else {
                        TLRPC.Chat chat = zz9Var.d;
                        textView.setText(fi6.a0(null, null, 2131747808, chat != null ? chat.title : ""));
                    }
                    zz9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    zs8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!zz9Var.J0) {
                    bm.g3(zz9Var.N0, 2000L);
                    if (zz9Var.u0 && !zz9Var.T && !zz9Var.I0 && zz9Var.s0 && we6.e(512) && (bitmap = zz9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = zz9.b(0, bitmap);
                        int b3 = zz9.b(2, bitmap);
                        bitmap.recycle();
                        int i = zz9Var.z0;
                        int i2 = zz9Var.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            zz9Var.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            zz9Var.C0 = i2;
                            zz9Var.D0 = b2;
                            zz9Var.E0 = b3;
                            zz9Var.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                zz9Var.q();
                break;
            case 5:
                zz9Var.dismiss();
                break;
            case 6:
                zz9Var.a0 = false;
                zz9Var.k(!zz9Var.n0, true);
                break;
            case 7:
                if (!zz9Var.K.I) {
                    zz9Var.k(false, true);
                    break;
                } else {
                    zz9Var.j();
                    break;
                }
            default:
                zz9 zz9Var2 = zz9.Q0;
                zz9Var.u();
                break;
        }
    }
}
