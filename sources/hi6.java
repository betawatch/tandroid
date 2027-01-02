// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ hi6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zj2[] zj2VarArr;
        byte b = this.a;
        int i = 0;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                p39 p39Var = ui6Var.K;
                byte b2 = ui6Var.l0;
                mj2 mj2Var = ui6Var.f;
                pj6 pj6Var = ui6Var.y0;
                if (pj6Var.I1()) {
                    pm.x1(ui6Var);
                } else if (b2 != 3 && (zj2VarArr = mj2Var.f) != null) {
                    for (int length = zj2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || mj2Var.f[length].length() != 0) {
                            mj2Var.f[length].requestFocus();
                            zj2 zj2Var = mj2Var.f[length];
                            zj2Var.setSelection(zj2Var.length());
                            pj6Var.d2(mj2Var.f[length]);
                        }
                    }
                }
                n39 n39Var = ui6Var.a;
                if (n39Var != null) {
                    n39Var.start();
                }
                if (b2 == 15) {
                    p39Var.getAnimatedDrawable().J(0, false, false);
                    p39Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                pm.h3(new hi6(ui6Var, (byte) 5));
                break;
            case 2:
                yg6 yg6Var = ui6Var.x;
                ui6Var.w0 = false;
                while (true) {
                    zj2[] zj2VarArr2 = ui6Var.f.f;
                    if (i < zj2VarArr2.length) {
                        zj2VarArr2[i].B(0.0f);
                        i++;
                    } else if (yg6Var.getCurrentView() != (ui6Var.l0 == 15 ? ui6Var.J : ui6Var.H)) {
                        yg6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                pm.h3(new hi6(ui6Var, (byte) 4));
                break;
            case 4:
                p39 p39Var2 = ui6Var.s;
                p39Var2.setAutoRepeat(true);
                n39 n39Var2 = ui6Var.U;
                n39Var2.J(0, false, false);
                n39Var2.G(1);
                p39Var2.setAnimation(n39Var2);
                p39Var2.d();
                break;
            case 5:
                n39 n39Var3 = ui6Var.V;
                n39Var3.v0 = new hi6(ui6Var, (byte) 8);
                p39 p39Var3 = ui6Var.s;
                p39Var3.setAutoRepeat(false);
                n39Var3.J(0, false, false);
                p39Var3.setAnimation(n39Var3);
                p39Var3.d();
                break;
            case 6:
                byte b3 = 2;
                try {
                    ui6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui6Var.getContext());
                String M0 = md6.M0(2131742045, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.a0(null, null, 2131752477, dja.l(new StringBuilder("+"), ui6Var.d, x98.g()));
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                bfVar.setOnDismissListener(new qi6(ui6Var, b3));
                alertDialog$Builder.o();
                break;
            case 7:
                ui6Var.postDelayed(new hi6(ui6Var, (byte) 9), 150L);
                break;
            case 8:
                pm.h3(new hi6(ui6Var, (byte) 10));
                break;
            case 9:
                mj2 mj2Var2 = ui6Var.f;
                mj2Var2.e = false;
                mj2Var2.f[0].requestFocus();
                while (true) {
                    zj2[] zj2VarArr3 = mj2Var2.f;
                    if (i >= zj2VarArr3.length) {
                        break;
                    } else {
                        zj2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                p39 p39Var4 = ui6Var.s;
                p39Var4.setAutoRepeat(false);
                p39Var4.setAnimation(ui6Var.a);
                break;
        }
    }
}
