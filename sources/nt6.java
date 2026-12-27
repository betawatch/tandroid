// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;

    public /* synthetic */ nt6(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wo2[] wo2VarArr;
        byte b = this.a;
        int i = 0;
        cu6 cu6Var = this.b;
        switch (b) {
            case 0:
                tj9 tj9Var = cu6Var.K;
                byte b2 = cu6Var.l0;
                jo2 jo2Var = cu6Var.f;
                xu6 xu6Var = cu6Var.y0;
                if (xu6Var.I1()) {
                    an.x1(cu6Var);
                } else if (b2 != 3 && (wo2VarArr = jo2Var.f) != null) {
                    for (int length = wo2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || jo2Var.f[length].length() != 0) {
                            jo2Var.f[length].requestFocus();
                            wo2 wo2Var = jo2Var.f[length];
                            wo2Var.setSelection(wo2Var.length());
                            xu6Var.d2(jo2Var.f[length]);
                        }
                    }
                }
                qj9 qj9Var = cu6Var.a;
                if (qj9Var != null) {
                    qj9Var.start();
                }
                if (b2 == 15) {
                    tj9Var.getAnimatedDrawable().J(0, false, false);
                    tj9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                an.h3(new nt6(cu6Var, (byte) 6));
                break;
            case 2:
                hs6 hs6Var = cu6Var.x;
                cu6Var.w0 = false;
                while (true) {
                    wo2[] wo2VarArr2 = cu6Var.f.f;
                    if (i < wo2VarArr2.length) {
                        wo2VarArr2[i].B(0.0f);
                        i++;
                    } else if (hs6Var.getCurrentView() != (cu6Var.l0 == 15 ? cu6Var.J : cu6Var.H)) {
                        hs6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                an.h3(new nt6(cu6Var, (byte) 4));
                break;
            case 4:
                tj9 tj9Var2 = cu6Var.s;
                tj9Var2.setAutoRepeat(true);
                qj9 qj9Var2 = cu6Var.U;
                qj9Var2.J(0, false, false);
                qj9Var2.G(1);
                tj9Var2.setAnimation(qj9Var2);
                tj9Var2.d();
                break;
            case 5:
                byte b3 = 2;
                try {
                    cu6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cu6Var.getContext());
                String M0 = qo6.M0(2131742144, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.a0(null, null, 2131752477, ayb.k(new StringBuilder("+"), cu6Var.d, wn8.g()));
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                dfVar.setOnDismissListener(new yt6(cu6Var, b3));
                alertDialog$Builder.o();
                break;
            case 6:
                qj9 qj9Var3 = cu6Var.V;
                qj9Var3.v0 = new nt6(cu6Var, (byte) 8);
                tj9 tj9Var3 = cu6Var.s;
                tj9Var3.setAutoRepeat(false);
                qj9Var3.J(0, false, false);
                tj9Var3.setAnimation(qj9Var3);
                tj9Var3.d();
                break;
            case 7:
                cu6Var.postDelayed(new nt6(cu6Var, (byte) 9), 150L);
                break;
            case 8:
                an.h3(new nt6(cu6Var, (byte) 10));
                break;
            case 9:
                jo2 jo2Var2 = cu6Var.f;
                jo2Var2.e = false;
                jo2Var2.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr3 = jo2Var2.f;
                    if (i >= wo2VarArr3.length) {
                        break;
                    } else {
                        wo2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                tj9 tj9Var4 = cu6Var.s;
                tj9Var4.setAutoRepeat(false);
                tj9Var4.setAnimation(cu6Var.a);
                break;
        }
    }
}
