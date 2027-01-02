// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg6 b;

    public /* synthetic */ tg6(zg6 zg6Var, byte b) {
        this.a = b;
        this.b = zg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        zg6 zg6Var = this.b;
        switch (b) {
            case 0:
                zg6Var.o();
                break;
            case 1:
                zg6Var.postDelayed(new tg6(zg6Var, (byte) 2), 150L);
                tg6 tg6Var = zg6Var.W;
                zg6Var.removeCallbacks(tg6Var);
                zg6Var.postDelayed(tg6Var, 3000L);
                zg6Var.V = true;
                break;
            case 2:
                xg6 xg6Var = zg6Var.a;
                xg6Var.e = false;
                xg6Var.f[0].requestFocus();
                while (true) {
                    zj2[] zj2VarArr = xg6Var.f;
                    if (i >= zj2VarArr.length) {
                        break;
                    } else {
                        zj2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                zg6Var.postDelayed(new tg6(zg6Var, (byte) 5), 150L);
                break;
            case 4:
                yg6 yg6Var = zg6Var.U;
                zg6Var.V = false;
                int i3 = 0;
                while (true) {
                    zj2[] zj2VarArr2 = zg6Var.a.f;
                    if (i3 >= zj2VarArr2.length) {
                        if (yg6Var.getCurrentView() != zg6Var.e) {
                            yg6Var.showNext();
                            FrameLayout frameLayout = zg6Var.h;
                            if (zg6Var.f.getVisibility() != 0 && zg6Var.d0.J != 3 && !zg6Var.T) {
                                z = true;
                            }
                            pm.Y3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        zj2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                xg6 xg6Var2 = zg6Var.a;
                xg6Var2.e = false;
                xg6Var2.f[0].requestFocus();
                while (true) {
                    zj2[] zj2VarArr3 = xg6Var2.f;
                    if (i2 >= zj2VarArr3.length) {
                        break;
                    } else {
                        zj2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                zg6Var.p(true);
                break;
            case 7:
                zg6Var.q();
                break;
            default:
                p39 p39Var = zg6Var.x;
                p39Var.getAnimatedDrawable().J(0, false, false);
                p39Var.d();
                xg6 xg6Var3 = zg6Var.a;
                if (xg6Var3 != null && xg6Var3.f != null) {
                    xg6Var3.setText("");
                    xg6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
