// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev9 b;

    public /* synthetic */ pu9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.e();
                break;
            case 1:
                ev9Var.q();
                break;
            case 2:
                ev9Var.d0 = false;
                ev9Var.k(!ev9Var.q0, true);
                break;
            case 3:
                ev9Var.dismiss();
                break;
            case 4:
                if (!ev9Var.N.L) {
                    ev9Var.k(false, true);
                    break;
                } else {
                    ev9Var.j();
                    break;
                }
            case 5:
                LaunchActivity launchActivity = ev9Var.a;
                Typeface typeface = pm.a;
                if (Settings.canDrawOverlays(launchActivity) && !iv9.c()) {
                    iv9.d(launchActivity);
                    break;
                }
                break;
            case 6:
                TextView textView = ev9Var.x;
                if (!ev9Var.x0 && !ev9Var.M0) {
                    if (gd2.w(14, ev9Var.d)) {
                        textView.setText(pm.X2(rf6.M0(2131747699, null)));
                    } else {
                        iqb iqbVar = ev9Var.d;
                        textView.setText(rf6.a0(null, null, 2131747698, iqbVar != null ? iqbVar.title : ""));
                    }
                    ev9Var.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    qp8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 7:
                if (!ev9Var.M0) {
                    pm.i3(ev9Var.Q0, 2000L);
                    if (ev9Var.x0 && !ev9Var.W && !ev9Var.L0 && ev9Var.v0 && a3i.e(512) && (bitmap = ev9Var.n.getBitmap(4, 4)) != null) {
                        int b2 = ev9.b(0, bitmap);
                        int b3 = ev9.b(2, bitmap);
                        bitmap.recycle();
                        int i = ev9Var.C0;
                        int i2 = ev9Var.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            ev9Var.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            ev9Var.F0 = i2;
                            ev9Var.G0 = b2;
                            ev9Var.H0 = b3;
                            ev9Var.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            default:
                ev9 ev9Var2 = ev9.T0;
                ev9Var.u();
                break;
        }
    }
}
