// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;

    public /* synthetic */ cg6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                ig6Var.o();
                break;
            case 1:
                ig6Var.postDelayed(new cg6(ig6Var, (byte) 2), 150L);
                cg6 cg6Var = ig6Var.T;
                ig6Var.removeCallbacks(cg6Var);
                ig6Var.postDelayed(cg6Var, 3000L);
                ig6Var.S = true;
                break;
            case 2:
                gg6 gg6Var = ig6Var.a;
                gg6Var.e = false;
                gg6Var.f[0].requestFocus();
                while (true) {
                    xk2[] xk2VarArr = gg6Var.f;
                    if (i >= xk2VarArr.length) {
                        break;
                    } else {
                        xk2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 3:
                ig6Var.postDelayed(new cg6(ig6Var, (byte) 5), 150L);
                break;
            case 4:
                hg6 hg6Var = ig6Var.R;
                ig6Var.S = false;
                int i3 = 0;
                while (true) {
                    xk2[] xk2VarArr2 = ig6Var.a.f;
                    if (i3 >= xk2VarArr2.length) {
                        if (hg6Var.getCurrentView() != ig6Var.e) {
                            hg6Var.showNext();
                            FrameLayout frameLayout = ig6Var.h;
                            if (ig6Var.f.getVisibility() != 0 && ig6Var.a0.G != 3 && !ig6Var.Q) {
                                z = true;
                            }
                            gl.U3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        xk2VarArr2[i3].A(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                gg6 gg6Var2 = ig6Var.a;
                gg6Var2.e = false;
                gg6Var2.f[0].requestFocus();
                while (true) {
                    xk2[] xk2VarArr3 = gg6Var2.f;
                    if (i2 >= xk2VarArr3.length) {
                        break;
                    } else {
                        xk2VarArr3[i2].A(0.0f);
                        i2++;
                    }
                }
            case 6:
                ig6Var.p(true);
                break;
            case 7:
                ig6Var.q();
                break;
            default:
                m49 m49Var = ig6Var.x;
                m49Var.getAnimatedDrawable().I(0, false, false);
                m49Var.d();
                gg6 gg6Var3 = ig6Var.a;
                if (gg6Var3 != null && gg6Var3.f != null) {
                    gg6Var3.setText("");
                    gg6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
