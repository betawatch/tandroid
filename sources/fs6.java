// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns6 b;

    public /* synthetic */ fs6(ns6 ns6Var, byte b) {
        this.a = b;
        this.b = ns6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                ns6Var.o();
                break;
            case 1:
                ns6Var.postDelayed(new fs6(ns6Var, (byte) 2), 150L);
                fs6 fs6Var = ns6Var.W;
                ns6Var.removeCallbacks(fs6Var);
                ns6Var.postDelayed(fs6Var, 3000L);
                ns6Var.V = true;
                break;
            case 2:
                ks6 ks6Var = ns6Var.a;
                ks6Var.e = false;
                ks6Var.f[0].requestFocus();
                while (true) {
                    cp2[] cp2VarArr = ks6Var.f;
                    if (i >= cp2VarArr.length) {
                        break;
                    } else {
                        cp2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                ns6Var.postDelayed(new fs6(ns6Var, (byte) 5), 150L);
                break;
            case 4:
                ls6 ls6Var = ns6Var.U;
                ns6Var.V = false;
                int i3 = 0;
                while (true) {
                    cp2[] cp2VarArr2 = ns6Var.a.f;
                    if (i3 >= cp2VarArr2.length) {
                        if (ls6Var.getCurrentView() != ns6Var.e) {
                            ls6Var.showNext();
                            FrameLayout frameLayout = ns6Var.h;
                            if (ns6Var.f.getVisibility() != 0 && ns6Var.d0.J != 3 && !ns6Var.T) {
                                z = true;
                            }
                            cn.X3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        cp2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                ks6 ks6Var2 = ns6Var.a;
                ks6Var2.e = false;
                ks6Var2.f[0].requestFocus();
                while (true) {
                    cp2[] cp2VarArr3 = ks6Var2.f;
                    if (i2 >= cp2VarArr3.length) {
                        break;
                    } else {
                        cp2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                ns6Var.p(true);
                break;
            case 7:
                ns6Var.q();
                break;
            default:
                yi9 yi9Var = ns6Var.x;
                yi9Var.getAnimatedDrawable().J(0, false, false);
                yi9Var.d();
                ks6 ks6Var3 = ns6Var.a;
                if (ks6Var3 != null && ks6Var3.f != null) {
                    ks6Var3.setText("");
                    ks6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
