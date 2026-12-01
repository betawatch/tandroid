// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ oj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rl2[] rl2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = bk6Var.H;
                dl2 dl2Var = bk6Var.f;
                byte b3 = bk6Var.i0;
                if (b3 != 3 && (rl2VarArr = dl2Var.f) != null) {
                    for (int length = rl2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || dl2Var.f[length].length() != 0) {
                            dl2Var.f[length].requestFocus();
                            rl2 rl2Var = dl2Var.f[length];
                            rl2Var.setSelection(rl2Var.length());
                            bk6Var.v0.L1(dl2Var.f[length]);
                        }
                    }
                }
                r69 r69Var = bk6Var.a;
                if (r69Var != null) {
                    r69Var.start();
                }
                if (b3 == 15) {
                    u69Var.getAnimatedDrawable().I(0, false, false);
                    u69Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                gl.d3(new oj6(bk6Var, (byte) 6));
                break;
            case 2:
                ki6 ki6Var = bk6Var.x;
                bk6Var.t0 = false;
                while (true) {
                    rl2[] rl2VarArr2 = bk6Var.f.f;
                    if (i < rl2VarArr2.length) {
                        rl2VarArr2[i].A(0.0f);
                        i++;
                    } else if (ki6Var.getCurrentView() != (bk6Var.i0 == 15 ? bk6Var.G : bk6Var.E)) {
                        ki6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                gl.d3(new oj6(bk6Var, (byte) 4));
                break;
            case 4:
                u69 u69Var2 = bk6Var.s;
                u69Var2.setAutoRepeat(true);
                r69 r69Var2 = bk6Var.R;
                r69Var2.I(0, false, false);
                r69Var2.F(1);
                u69Var2.setAnimation(r69Var2);
                u69Var2.d();
                break;
            case 5:
                try {
                    bk6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bk6Var.getContext());
                String M0 = ve6.M0(2131742348, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.a0(null, null, 2131752507, nsb.l(new StringBuilder("+"), bk6Var.d, ob8.f()));
                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                hdVar.setOnDismissListener(new wj6(bk6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                r69 r69Var3 = bk6Var.S;
                r69Var3.u0 = new oj6(bk6Var, (byte) 8);
                u69 u69Var3 = bk6Var.s;
                u69Var3.setAutoRepeat(false);
                r69Var3.I(0, false, false);
                u69Var3.setAnimation(r69Var3);
                u69Var3.d();
                break;
            case 7:
                bk6Var.postDelayed(new oj6(bk6Var, (byte) 9), 150L);
                break;
            case 8:
                gl.d3(new oj6(bk6Var, (byte) 10));
                break;
            case 9:
                dl2 dl2Var2 = bk6Var.f;
                dl2Var2.e = false;
                dl2Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr3 = dl2Var2.f;
                    if (i >= rl2VarArr3.length) {
                        break;
                    } else {
                        rl2VarArr3[i].A(0.0f);
                        i++;
                    }
                }
            default:
                u69 u69Var4 = bk6Var.s;
                u69Var4.setAutoRepeat(false);
                u69Var4.setAnimation(bk6Var.a);
                break;
        }
    }
}
