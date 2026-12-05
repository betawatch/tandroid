// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl6 b;

    public /* synthetic */ tk6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        em2[] em2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                x89 x89Var = gl6Var.H;
                ql2 ql2Var = gl6Var.f;
                byte b3 = gl6Var.i0;
                if (b3 != 3 && (em2VarArr = ql2Var.f) != null) {
                    for (int length = em2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ql2Var.f[length].length() != 0) {
                            ql2Var.f[length].requestFocus();
                            em2 em2Var = ql2Var.f[length];
                            em2Var.setSelection(em2Var.length());
                            gl6Var.v0.M1(ql2Var.f[length]);
                        }
                    }
                }
                u89 u89Var = gl6Var.a;
                if (u89Var != null) {
                    u89Var.start();
                }
                if (b3 == 15) {
                    x89Var.getAnimatedDrawable().J(0, false, false);
                    x89Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                pl.e3(new tk6(gl6Var, (byte) 6));
                break;
            case 2:
                pj6 pj6Var = gl6Var.x;
                gl6Var.t0 = false;
                while (true) {
                    em2[] em2VarArr2 = gl6Var.f.f;
                    if (i < em2VarArr2.length) {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    } else if (pj6Var.getCurrentView() != (gl6Var.i0 == 15 ? gl6Var.G : gl6Var.E)) {
                        pj6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                pl.e3(new tk6(gl6Var, (byte) 4));
                break;
            case 4:
                x89 x89Var2 = gl6Var.s;
                x89Var2.setAutoRepeat(true);
                u89 u89Var2 = gl6Var.R;
                u89Var2.J(0, false, false);
                u89Var2.G(1);
                x89Var2.setAnimation(u89Var2);
                x89Var2.d();
                break;
            case 5:
                try {
                    gl6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gl6Var.getContext());
                String M0 = ag6.M0(2131742297, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.a0(null, null, 2131752507, wub.l(new StringBuilder("+"), gl6Var.d, nd8.g()));
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                qdVar.setOnDismissListener(new bl6(gl6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                u89 u89Var3 = gl6Var.S;
                u89Var3.u0 = new tk6(gl6Var, (byte) 8);
                x89 x89Var3 = gl6Var.s;
                x89Var3.setAutoRepeat(false);
                u89Var3.J(0, false, false);
                x89Var3.setAnimation(u89Var3);
                x89Var3.d();
                break;
            case 7:
                gl6Var.postDelayed(new tk6(gl6Var, (byte) 9), 150L);
                break;
            case 8:
                pl.e3(new tk6(gl6Var, (byte) 10));
                break;
            case 9:
                ql2 ql2Var2 = gl6Var.f;
                ql2Var2.e = false;
                ql2Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = ql2Var2.f;
                    if (i >= em2VarArr3.length) {
                        break;
                    } else {
                        em2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                x89 x89Var4 = gl6Var.s;
                x89Var4.setAutoRepeat(false);
                x89Var4.setAnimation(gl6Var.a);
                break;
        }
    }
}
