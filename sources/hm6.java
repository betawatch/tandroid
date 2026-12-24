// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm6 b;

    public /* synthetic */ hm6(nm6 nm6Var, byte b) {
        this.a = b;
        this.b = nm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        nm6 nm6Var = this.b;
        switch (b) {
            case 0:
                nm6Var.o();
                break;
            case 1:
                nm6Var.postDelayed(new hm6(nm6Var, (byte) 2), 150L);
                hm6 hm6Var = nm6Var.T;
                nm6Var.removeCallbacks(hm6Var);
                nm6Var.postDelayed(hm6Var, 3000L);
                nm6Var.S = true;
                break;
            case 2:
                lm6 lm6Var = nm6Var.a;
                lm6Var.e = false;
                lm6Var.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr = lm6Var.f;
                    if (i >= ym2VarArr.length) {
                        break;
                    } else {
                        ym2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                nm6Var.postDelayed(new hm6(nm6Var, (byte) 5), 150L);
                break;
            case 4:
                mm6 mm6Var = nm6Var.R;
                nm6Var.S = false;
                int i3 = 0;
                while (true) {
                    ym2[] ym2VarArr2 = nm6Var.a.f;
                    if (i3 >= ym2VarArr2.length) {
                        if (mm6Var.getCurrentView() != nm6Var.e) {
                            mm6Var.showNext();
                            FrameLayout frameLayout = nm6Var.h;
                            if (nm6Var.f.getVisibility() != 0 && nm6Var.a0.G != 3 && !nm6Var.Q) {
                                z = true;
                            }
                            bm.X3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        ym2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                lm6 lm6Var2 = nm6Var.a;
                lm6Var2.e = false;
                lm6Var2.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr3 = lm6Var2.f;
                    if (i2 >= ym2VarArr3.length) {
                        break;
                    } else {
                        ym2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                nm6Var.p(true);
                break;
            case 7:
                nm6Var.q();
                break;
            default:
                fd9 fd9Var = nm6Var.x;
                fd9Var.getAnimatedDrawable().J(0, false, false);
                fd9Var.d();
                lm6 lm6Var3 = nm6Var.a;
                if (lm6Var3 != null && lm6Var3.f != null) {
                    lm6Var3.setText("");
                    lm6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
