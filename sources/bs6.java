// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js6 b;

    public /* synthetic */ bs6(js6 js6Var, byte b) {
        this.a = b;
        this.b = js6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        js6 js6Var = this.b;
        switch (b) {
            case 0:
                js6Var.o();
                break;
            case 1:
                js6Var.postDelayed(new bs6(js6Var, (byte) 2), 150L);
                bs6 bs6Var = js6Var.W;
                js6Var.removeCallbacks(bs6Var);
                js6Var.postDelayed(bs6Var, 3000L);
                js6Var.V = true;
                break;
            case 2:
                gs6 gs6Var = js6Var.a;
                gs6Var.e = false;
                gs6Var.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr = gs6Var.f;
                    if (i >= wo2VarArr.length) {
                        break;
                    } else {
                        wo2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                js6Var.postDelayed(new bs6(js6Var, (byte) 5), 150L);
                break;
            case 4:
                hs6 hs6Var = js6Var.U;
                js6Var.V = false;
                int i3 = 0;
                while (true) {
                    wo2[] wo2VarArr2 = js6Var.a.f;
                    if (i3 >= wo2VarArr2.length) {
                        if (hs6Var.getCurrentView() != js6Var.e) {
                            hs6Var.showNext();
                            FrameLayout frameLayout = js6Var.h;
                            if (js6Var.f.getVisibility() != 0 && js6Var.d0.J != 3 && !js6Var.T) {
                                z = true;
                            }
                            an.Y3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        wo2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                gs6 gs6Var2 = js6Var.a;
                gs6Var2.e = false;
                gs6Var2.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr3 = gs6Var2.f;
                    if (i2 >= wo2VarArr3.length) {
                        break;
                    } else {
                        wo2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                js6Var.p(true);
                break;
            case 7:
                js6Var.q();
                break;
            default:
                tj9 tj9Var = js6Var.x;
                tj9Var.getAnimatedDrawable().J(0, false, false);
                tj9Var.d();
                gs6 gs6Var3 = js6Var.a;
                if (gs6Var3 != null && gs6Var3.f != null) {
                    gs6Var3.setText("");
                    gs6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
