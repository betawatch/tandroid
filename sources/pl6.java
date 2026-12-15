// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl6 b;

    public /* synthetic */ pl6(vl6 vl6Var, byte b) {
        this.a = b;
        this.b = vl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        vl6 vl6Var = this.b;
        switch (b) {
            case 0:
                vl6Var.o();
                break;
            case 1:
                vl6Var.postDelayed(new pl6(vl6Var, (byte) 2), 150L);
                pl6 pl6Var = vl6Var.T;
                vl6Var.removeCallbacks(pl6Var);
                vl6Var.postDelayed(pl6Var, 3000L);
                vl6Var.S = true;
                break;
            case 2:
                tl6 tl6Var = vl6Var.a;
                tl6Var.e = false;
                tl6Var.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr = tl6Var.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                vl6Var.postDelayed(new pl6(vl6Var, (byte) 5), 150L);
                break;
            case 4:
                ul6 ul6Var = vl6Var.R;
                vl6Var.S = false;
                int i3 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = vl6Var.a.f;
                    if (i3 >= zm2VarArr2.length) {
                        if (ul6Var.getCurrentView() != vl6Var.e) {
                            ul6Var.showNext();
                            FrameLayout frameLayout = vl6Var.h;
                            if (vl6Var.f.getVisibility() != 0 && vl6Var.a0.G != 3 && !vl6Var.Q) {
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
                tl6 tl6Var2 = vl6Var.a;
                tl6Var2.e = false;
                tl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = tl6Var2.f;
                    if (i2 >= zm2VarArr3.length) {
                        break;
                    } else {
                        zm2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                vl6Var.p(true);
                break;
            case 7:
                vl6Var.q();
                break;
            default:
                db9 db9Var = vl6Var.x;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                tl6 tl6Var3 = vl6Var.a;
                if (tl6Var3 != null && tl6Var3.f != null) {
                    tl6Var3.setText("");
                    tl6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
