// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al6 b;

    public /* synthetic */ uk6(al6 al6Var, byte b) {
        this.a = b;
        this.b = al6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        al6 al6Var = this.b;
        switch (b) {
            case 0:
                al6Var.o();
                break;
            case 1:
                al6Var.postDelayed(new uk6(al6Var, (byte) 2), 150L);
                uk6 uk6Var = al6Var.T;
                al6Var.removeCallbacks(uk6Var);
                al6Var.postDelayed(uk6Var, 3000L);
                al6Var.S = true;
                break;
            case 2:
                yk6 yk6Var = al6Var.a;
                yk6Var.e = false;
                yk6Var.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr = yk6Var.f;
                    if (i >= nm2VarArr.length) {
                        break;
                    } else {
                        nm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                al6Var.postDelayed(new uk6(al6Var, (byte) 5), 150L);
                break;
            case 4:
                zk6 zk6Var = al6Var.R;
                al6Var.S = false;
                int i3 = 0;
                while (true) {
                    nm2[] nm2VarArr2 = al6Var.a.f;
                    if (i3 >= nm2VarArr2.length) {
                        if (zk6Var.getCurrentView() != al6Var.e) {
                            zk6Var.showNext();
                            FrameLayout frameLayout = al6Var.h;
                            if (al6Var.f.getVisibility() != 0 && al6Var.a0.G != 3 && !al6Var.Q) {
                                z = true;
                            }
                            bm.W3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        nm2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                yk6 yk6Var2 = al6Var.a;
                yk6Var2.e = false;
                yk6Var2.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr3 = yk6Var2.f;
                    if (i2 >= nm2VarArr3.length) {
                        break;
                    } else {
                        nm2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                al6Var.p(true);
                break;
            case 7:
                al6Var.q();
                break;
            default:
                la9 la9Var = al6Var.x;
                la9Var.getAnimatedDrawable().J(0, false, false);
                la9Var.d();
                yk6 yk6Var3 = al6Var.a;
                if (yk6Var3 != null && yk6Var3.f != null) {
                    yk6Var3.setText("");
                    yk6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
