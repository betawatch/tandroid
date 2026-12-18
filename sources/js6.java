// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;

    public /* synthetic */ js6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co2[] co2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                ei9 ei9Var = ys6Var.K;
                on2 on2Var = ys6Var.f;
                byte b3 = ys6Var.l0;
                if (b3 != 3 && (co2VarArr = on2Var.f) != null) {
                    for (int length = co2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || on2Var.f[length].length() != 0) {
                            on2Var.f[length].requestFocus();
                            co2 co2Var = on2Var.f[length];
                            co2Var.setSelection(co2Var.length());
                            ys6Var.y0.V1(on2Var.f[length]);
                        }
                    }
                }
                bi9 bi9Var = ys6Var.a;
                if (bi9Var != null) {
                    bi9Var.start();
                }
                if (b3 == 15) {
                    ei9Var.getAnimatedDrawable().J(0, false, false);
                    ei9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                cm.f3(new js6(ys6Var, (byte) 6));
                break;
            case 2:
                er6 er6Var = ys6Var.x;
                ys6Var.w0 = false;
                while (true) {
                    co2[] co2VarArr2 = ys6Var.f.f;
                    if (i < co2VarArr2.length) {
                        co2VarArr2[i].B(0.0f);
                        i++;
                    } else if (er6Var.getCurrentView() != (ys6Var.l0 == 15 ? ys6Var.J : ys6Var.H)) {
                        er6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                cm.f3(new js6(ys6Var, (byte) 4));
                break;
            case 4:
                ei9 ei9Var2 = ys6Var.s;
                ei9Var2.setAutoRepeat(true);
                bi9 bi9Var2 = ys6Var.U;
                bi9Var2.J(0, false, false);
                bi9Var2.G(1);
                ei9Var2.setAnimation(bi9Var2);
                ei9Var2.d();
                break;
            case 5:
                try {
                    ys6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ys6Var.getContext());
                String M0 = on6.M0(2131742217, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.a0(null, null, 2131752509, cyb.i(new StringBuilder("+"), ys6Var.d, om8.g()));
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                eeVar.setOnDismissListener(new ts6(ys6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                bi9 bi9Var3 = ys6Var.V;
                bi9Var3.v0 = new js6(ys6Var, (byte) 8);
                ei9 ei9Var3 = ys6Var.s;
                ei9Var3.setAutoRepeat(false);
                bi9Var3.J(0, false, false);
                ei9Var3.setAnimation(bi9Var3);
                ei9Var3.d();
                break;
            case 7:
                ys6Var.postDelayed(new js6(ys6Var, (byte) 9), 150L);
                break;
            case 8:
                cm.f3(new js6(ys6Var, (byte) 10));
                break;
            case 9:
                on2 on2Var2 = ys6Var.f;
                on2Var2.e = false;
                on2Var2.f[0].requestFocus();
                while (true) {
                    co2[] co2VarArr3 = on2Var2.f;
                    if (i >= co2VarArr3.length) {
                        break;
                    } else {
                        co2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                ei9 ei9Var4 = ys6Var.s;
                ei9Var4.setAutoRepeat(false);
                ei9Var4.setAnimation(ys6Var.a);
                break;
        }
    }
}
