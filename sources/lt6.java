// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;

    public /* synthetic */ lt6(au6 au6Var, byte b) {
        this.a = b;
        this.b = au6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vo2[] vo2VarArr;
        byte b = this.a;
        int i = 0;
        au6 au6Var = this.b;
        switch (b) {
            case 0:
                ti9 ti9Var = au6Var.K;
                byte b2 = au6Var.l0;
                io2 io2Var = au6Var.f;
                vu6 vu6Var = au6Var.y0;
                if (vu6Var.I1()) {
                    an.x1(au6Var);
                } else if (b2 != 3 && (vo2VarArr = io2Var.f) != null) {
                    for (int length = vo2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || io2Var.f[length].length() != 0) {
                            io2Var.f[length].requestFocus();
                            vo2 vo2Var = io2Var.f[length];
                            vo2Var.setSelection(vo2Var.length());
                            vu6Var.d2(io2Var.f[length]);
                        }
                    }
                }
                qi9 qi9Var = au6Var.a;
                if (qi9Var != null) {
                    qi9Var.start();
                }
                if (b2 == 15) {
                    ti9Var.getAnimatedDrawable().J(0, false, false);
                    ti9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                an.h3(new lt6(au6Var, (byte) 6));
                break;
            case 2:
                fs6 fs6Var = au6Var.x;
                au6Var.w0 = false;
                while (true) {
                    vo2[] vo2VarArr2 = au6Var.f.f;
                    if (i < vo2VarArr2.length) {
                        vo2VarArr2[i].B(0.0f);
                        i++;
                    } else if (fs6Var.getCurrentView() != (au6Var.l0 == 15 ? au6Var.J : au6Var.H)) {
                        fs6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                an.h3(new lt6(au6Var, (byte) 4));
                break;
            case 4:
                ti9 ti9Var2 = au6Var.s;
                ti9Var2.setAutoRepeat(true);
                qi9 qi9Var2 = au6Var.U;
                qi9Var2.J(0, false, false);
                qi9Var2.G(1);
                ti9Var2.setAnimation(qi9Var2);
                ti9Var2.d();
                break;
            case 5:
                byte b3 = 2;
                try {
                    au6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(au6Var.getContext());
                String M0 = oo6.M0(2131742144, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.a0(null, null, 2131752477, uwb.k(new StringBuilder("+"), au6Var.d, wm8.g()));
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                dfVar.setOnDismissListener(new wt6(au6Var, b3));
                alertDialog$Builder.o();
                break;
            case 6:
                qi9 qi9Var3 = au6Var.V;
                qi9Var3.v0 = new lt6(au6Var, (byte) 8);
                ti9 ti9Var3 = au6Var.s;
                ti9Var3.setAutoRepeat(false);
                qi9Var3.J(0, false, false);
                ti9Var3.setAnimation(qi9Var3);
                ti9Var3.d();
                break;
            case 7:
                au6Var.postDelayed(new lt6(au6Var, (byte) 9), 150L);
                break;
            case 8:
                an.h3(new lt6(au6Var, (byte) 10));
                break;
            case 9:
                io2 io2Var2 = au6Var.f;
                io2Var2.e = false;
                io2Var2.f[0].requestFocus();
                while (true) {
                    vo2[] vo2VarArr3 = io2Var2.f;
                    if (i >= vo2VarArr3.length) {
                        break;
                    } else {
                        vo2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                ti9 ti9Var4 = au6Var.s;
                ti9Var4.setAutoRepeat(false);
                ti9Var4.setAnimation(au6Var.a);
                break;
        }
    }
}
