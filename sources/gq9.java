// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq9 b;

    public /* synthetic */ gq9(vq9 vq9Var, byte b) {
        this.a = b;
        this.b = vq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.e();
                break;
            case 1:
                vq9Var.q();
                break;
            case 2:
                vq9Var.d0 = false;
                vq9Var.k(!vq9Var.q0, true);
                break;
            case 3:
                vq9Var.dismiss();
                break;
            case 4:
                if (!vq9Var.N.L) {
                    vq9Var.k(false, true);
                    break;
                } else {
                    vq9Var.j();
                    break;
                }
            case 5:
                LaunchActivity launchActivity = vq9Var.a;
                Typeface typeface = pm.a;
                if (Settings.canDrawOverlays(launchActivity) && !ar9.d()) {
                    ar9.e(launchActivity);
                    break;
                }
                break;
            case 6:
                TextView textView = vq9Var.x;
                if (!vq9Var.x0 && !vq9Var.M0) {
                    if (lc2.w(14, vq9Var.d)) {
                        textView.setText(pm.X2(md6.M0(2131747699, null)));
                    } else {
                        jlb jlbVar = vq9Var.d;
                        textView.setText(md6.a0(null, null, 2131747698, jlbVar != null ? jlbVar.title : ""));
                    }
                    vq9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    qm8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 7:
                if (!vq9Var.M0) {
                    pm.i3(vq9Var.Q0, 2000L);
                    if (vq9Var.x0 && !vq9Var.W && !vq9Var.L0 && vq9Var.v0 && a3i.e(512) && (bitmap = vq9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = vq9.b(0, bitmap);
                        int b3 = vq9.b(2, bitmap);
                        bitmap.recycle();
                        int i = vq9Var.C0;
                        int i2 = vq9Var.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            vq9Var.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            vq9Var.F0 = i2;
                            vq9Var.G0 = b2;
                            vq9Var.H0 = b3;
                            vq9Var.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            default:
                vq9 vq9Var2 = vq9.T0;
                vq9Var.u();
                break;
        }
    }
}
