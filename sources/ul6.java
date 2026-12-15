// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;

    public /* synthetic */ ul6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                am6Var.o();
                break;
            case 1:
                am6Var.postDelayed(new ul6(am6Var, (byte) 2), 150L);
                ul6 ul6Var = am6Var.T;
                am6Var.removeCallbacks(ul6Var);
                am6Var.postDelayed(ul6Var, 3000L);
                am6Var.S = true;
                break;
            case 2:
                yl6 yl6Var = am6Var.a;
                yl6Var.e = false;
                yl6Var.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr = yl6Var.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                am6Var.postDelayed(new ul6(am6Var, (byte) 5), 150L);
                break;
            case 4:
                zl6 zl6Var = am6Var.R;
                am6Var.S = false;
                int i3 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = am6Var.a.f;
                    if (i3 >= zm2VarArr2.length) {
                        if (zl6Var.getCurrentView() != am6Var.e) {
                            zl6Var.showNext();
                            FrameLayout frameLayout = am6Var.h;
                            if (am6Var.f.getVisibility() != 0 && am6Var.a0.G != 3 && !am6Var.Q) {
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
                yl6 yl6Var2 = am6Var.a;
                yl6Var2.e = false;
                yl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = yl6Var2.f;
                    if (i2 >= zm2VarArr3.length) {
                        break;
                    } else {
                        zm2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                am6Var.p(true);
                break;
            case 7:
                am6Var.q();
                break;
            default:
                jb9 jb9Var = am6Var.x;
                jb9Var.getAnimatedDrawable().J(0, false, false);
                jb9Var.d();
                yl6 yl6Var3 = am6Var.a;
                if (yl6Var3 != null && yl6Var3.f != null) {
                    yl6Var3.setText("");
                    yl6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
