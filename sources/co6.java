// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class co6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ co6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        im2[] im2VarArr;
        byte b = this.a;
        int i = 0;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = po6Var.K;
                byte b2 = po6Var.l0;
                vl2 vl2Var = po6Var.f;
                kp6 kp6Var = po6Var.y0;
                if (kp6Var.I1()) {
                    nm.x1(po6Var);
                } else if (b2 != 3 && (im2VarArr = vl2Var.f) != null) {
                    for (int length = im2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || vl2Var.f[length].length() != 0) {
                            vl2Var.f[length].requestFocus();
                            im2 im2Var = vl2Var.f[length];
                            im2Var.setSelection(im2Var.length());
                            kp6Var.d2(vl2Var.f[length]);
                        }
                    }
                }
                ic9 ic9Var = po6Var.a;
                if (ic9Var != null) {
                    ic9Var.start();
                }
                if (b2 == 15) {
                    lc9Var.getAnimatedDrawable().J(0, false, false);
                    lc9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                nm.h3(new co6(po6Var, (byte) 6));
                break;
            case 2:
                um6 um6Var = po6Var.x;
                po6Var.w0 = false;
                while (true) {
                    im2[] im2VarArr2 = po6Var.f.f;
                    if (i < im2VarArr2.length) {
                        im2VarArr2[i].B(0.0f);
                        i++;
                    } else if (um6Var.getCurrentView() != (po6Var.l0 == 15 ? po6Var.J : po6Var.H)) {
                        um6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                nm.h3(new co6(po6Var, (byte) 4));
                break;
            case 4:
                lc9 lc9Var2 = po6Var.s;
                lc9Var2.setAutoRepeat(true);
                ic9 ic9Var2 = po6Var.U;
                ic9Var2.J(0, false, false);
                ic9Var2.G(1);
                lc9Var2.setAnimation(ic9Var2);
                lc9Var2.d();
                break;
            case 5:
                byte b3 = 2;
                try {
                    po6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getContext());
                String M0 = fj6.M0(2131742109, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.a0(null, null, 2131752477, mob.l(new StringBuilder("+"), po6Var.d, kh8.g()));
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                zeVar.setOnDismissListener(new lo6(po6Var, b3));
                alertDialog$Builder.o();
                break;
            case 6:
                ic9 ic9Var3 = po6Var.V;
                ic9Var3.v0 = new co6(po6Var, (byte) 8);
                lc9 lc9Var3 = po6Var.s;
                lc9Var3.setAutoRepeat(false);
                ic9Var3.J(0, false, false);
                lc9Var3.setAnimation(ic9Var3);
                lc9Var3.d();
                break;
            case 7:
                po6Var.postDelayed(new co6(po6Var, (byte) 9), 150L);
                break;
            case 8:
                nm.h3(new co6(po6Var, (byte) 10));
                break;
            case 9:
                vl2 vl2Var2 = po6Var.f;
                vl2Var2.e = false;
                vl2Var2.f[0].requestFocus();
                while (true) {
                    im2[] im2VarArr3 = vl2Var2.f;
                    if (i >= im2VarArr3.length) {
                        break;
                    } else {
                        im2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                lc9 lc9Var4 = po6Var.s;
                lc9Var4.setAutoRepeat(false);
                lc9Var4.setAnimation(po6Var.a);
                break;
        }
    }
}
