// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;

    public /* synthetic */ pm6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                vm6Var.o();
                break;
            case 1:
                vm6Var.postDelayed(new pm6(vm6Var, (byte) 2), 150L);
                pm6 pm6Var = vm6Var.W;
                vm6Var.removeCallbacks(pm6Var);
                vm6Var.postDelayed(pm6Var, 3000L);
                vm6Var.V = true;
                break;
            case 2:
                tm6 tm6Var = vm6Var.a;
                tm6Var.e = false;
                tm6Var.f[0].requestFocus();
                while (true) {
                    im2[] im2VarArr = tm6Var.f;
                    if (i >= im2VarArr.length) {
                        break;
                    } else {
                        im2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                vm6Var.postDelayed(new pm6(vm6Var, (byte) 5), 150L);
                break;
            case 4:
                um6 um6Var = vm6Var.U;
                vm6Var.V = false;
                int i3 = 0;
                while (true) {
                    im2[] im2VarArr2 = vm6Var.a.f;
                    if (i3 >= im2VarArr2.length) {
                        if (um6Var.getCurrentView() != vm6Var.e) {
                            um6Var.showNext();
                            FrameLayout frameLayout = vm6Var.h;
                            if (vm6Var.f.getVisibility() != 0 && vm6Var.d0.J != 3 && !vm6Var.T) {
                                z = true;
                            }
                            nm.Y3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        im2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                tm6 tm6Var2 = vm6Var.a;
                tm6Var2.e = false;
                tm6Var2.f[0].requestFocus();
                while (true) {
                    im2[] im2VarArr3 = tm6Var2.f;
                    if (i2 >= im2VarArr3.length) {
                        break;
                    } else {
                        im2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                vm6Var.q(true);
                break;
            case 7:
                vm6Var.r();
                break;
            default:
                lc9 lc9Var = vm6Var.x;
                lc9Var.getAnimatedDrawable().J(0, false, false);
                lc9Var.d();
                tm6 tm6Var3 = vm6Var.a;
                if (tm6Var3 != null && tm6Var3.f != null) {
                    tm6Var3.setText("");
                    tm6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
