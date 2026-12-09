// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm6 b;

    public /* synthetic */ em6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nm2[] nm2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                la9 la9Var = rm6Var.H;
                zl2 zl2Var = rm6Var.f;
                byte b3 = rm6Var.i0;
                if (b3 != 3 && (nm2VarArr = zl2Var.f) != null) {
                    for (int length = nm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || zl2Var.f[length].length() != 0) {
                            zl2Var.f[length].requestFocus();
                            nm2 nm2Var = zl2Var.f[length];
                            nm2Var.setSelection(nm2Var.length());
                            rm6Var.v0.N1(zl2Var.f[length]);
                        }
                    }
                }
                ia9 ia9Var = rm6Var.a;
                if (ia9Var != null) {
                    ia9Var.start();
                }
                if (b3 == 15) {
                    la9Var.getAnimatedDrawable().J(0, false, false);
                    la9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                bm.f3(new em6(rm6Var, (byte) 6));
                break;
            case 2:
                zk6 zk6Var = rm6Var.x;
                rm6Var.t0 = false;
                while (true) {
                    nm2[] nm2VarArr2 = rm6Var.f.f;
                    if (i < nm2VarArr2.length) {
                        nm2VarArr2[i].B(0.0f);
                        i++;
                    } else if (zk6Var.getCurrentView() != (rm6Var.i0 == 15 ? rm6Var.G : rm6Var.E)) {
                        zk6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                bm.f3(new em6(rm6Var, (byte) 4));
                break;
            case 4:
                la9 la9Var2 = rm6Var.s;
                la9Var2.setAutoRepeat(true);
                ia9 ia9Var2 = rm6Var.R;
                ia9Var2.J(0, false, false);
                ia9Var2.G(1);
                la9Var2.setAnimation(ia9Var2);
                la9Var2.d();
                break;
            case 5:
                try {
                    rm6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rm6Var.getContext());
                String M0 = kh6.M0(2131742289, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.a0(null, null, 2131752508, kwb.k(new StringBuilder("+"), rm6Var.d, ze8.g()));
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                deVar.setOnDismissListener(new nm6(rm6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                ia9 ia9Var3 = rm6Var.S;
                ia9Var3.u0 = new em6(rm6Var, (byte) 8);
                la9 la9Var3 = rm6Var.s;
                la9Var3.setAutoRepeat(false);
                ia9Var3.J(0, false, false);
                la9Var3.setAnimation(ia9Var3);
                la9Var3.d();
                break;
            case 7:
                rm6Var.postDelayed(new em6(rm6Var, (byte) 9), 150L);
                break;
            case 8:
                bm.f3(new em6(rm6Var, (byte) 10));
                break;
            case 9:
                zl2 zl2Var2 = rm6Var.f;
                zl2Var2.e = false;
                zl2Var2.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr3 = zl2Var2.f;
                    if (i >= nm2VarArr3.length) {
                        break;
                    } else {
                        nm2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                la9 la9Var4 = rm6Var.s;
                la9Var4.setAutoRepeat(false);
                la9Var4.setAnimation(rm6Var.a);
                break;
        }
    }
}
