// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li6 b;

    public /* synthetic */ fi6(li6 li6Var, byte b) {
        this.a = b;
        this.b = li6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        li6 li6Var = this.b;
        switch (b) {
            case 0:
                li6Var.o();
                break;
            case 1:
                li6Var.postDelayed(new fi6(li6Var, (byte) 2), 150L);
                fi6 fi6Var = li6Var.T;
                li6Var.removeCallbacks(fi6Var);
                li6Var.postDelayed(fi6Var, 3000L);
                li6Var.S = true;
                break;
            case 2:
                ji6 ji6Var = li6Var.a;
                ji6Var.e = false;
                ji6Var.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr = ji6Var.f;
                    if (i >= rl2VarArr.length) {
                        break;
                    } else {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 3:
                li6Var.postDelayed(new fi6(li6Var, (byte) 5), 150L);
                break;
            case 4:
                ki6 ki6Var = li6Var.R;
                li6Var.S = false;
                int i3 = 0;
                while (true) {
                    rl2[] rl2VarArr2 = li6Var.a.f;
                    if (i3 >= rl2VarArr2.length) {
                        if (ki6Var.getCurrentView() != li6Var.e) {
                            ki6Var.showNext();
                            FrameLayout frameLayout = li6Var.h;
                            if (li6Var.f.getVisibility() != 0 && li6Var.a0.G != 3 && !li6Var.Q) {
                                z = true;
                            }
                            gl.U3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        rl2VarArr2[i3].A(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                ji6 ji6Var2 = li6Var.a;
                ji6Var2.e = false;
                ji6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr3 = ji6Var2.f;
                    if (i2 >= rl2VarArr3.length) {
                        break;
                    } else {
                        rl2VarArr3[i2].A(0.0f);
                        i2++;
                    }
                }
            case 6:
                li6Var.p(true);
                break;
            case 7:
                li6Var.q();
                break;
            default:
                u69 u69Var = li6Var.x;
                u69Var.getAnimatedDrawable().I(0, false, false);
                u69Var.d();
                ji6 ji6Var3 = li6Var.a;
                if (ji6Var3 != null && ji6Var3.f != null) {
                    ji6Var3.setText("");
                    ji6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
