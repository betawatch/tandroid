// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl6 b;

    public /* synthetic */ rl6(xl6 xl6Var, byte b) {
        this.a = b;
        this.b = xl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        xl6 xl6Var = this.b;
        switch (b) {
            case 0:
                xl6Var.o();
                break;
            case 1:
                xl6Var.postDelayed(new rl6(xl6Var, (byte) 2), 150L);
                rl6 rl6Var = xl6Var.T;
                xl6Var.removeCallbacks(rl6Var);
                xl6Var.postDelayed(rl6Var, 3000L);
                xl6Var.S = true;
                break;
            case 2:
                vl6 vl6Var = xl6Var.a;
                vl6Var.e = false;
                vl6Var.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr = vl6Var.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                xl6Var.postDelayed(new rl6(xl6Var, (byte) 5), 150L);
                break;
            case 4:
                wl6 wl6Var = xl6Var.R;
                xl6Var.S = false;
                int i3 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = xl6Var.a.f;
                    if (i3 >= zm2VarArr2.length) {
                        if (wl6Var.getCurrentView() != xl6Var.e) {
                            wl6Var.showNext();
                            FrameLayout frameLayout = xl6Var.h;
                            if (xl6Var.f.getVisibility() != 0 && xl6Var.a0.G != 3 && !xl6Var.Q) {
                                z = true;
                            }
                            bm.W3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        zm2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                vl6 vl6Var2 = xl6Var.a;
                vl6Var2.e = false;
                vl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = vl6Var2.f;
                    if (i2 >= zm2VarArr3.length) {
                        break;
                    } else {
                        zm2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                xl6Var.p(true);
                break;
            case 7:
                xl6Var.q();
                break;
            default:
                gb9 gb9Var = xl6Var.x;
                gb9Var.getAnimatedDrawable().J(0, false, false);
                gb9Var.d();
                vl6 vl6Var3 = xl6Var.a;
                if (vl6Var3 != null && vl6Var3.f != null) {
                    vl6Var3.setText("");
                    vl6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
