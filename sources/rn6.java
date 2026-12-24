// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo6 b;

    public /* synthetic */ rn6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ym2[] ym2VarArr;
        byte b = this.a;
        int i = 0;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = fo6Var.H;
                byte b2 = fo6Var.i0;
                lm2 lm2Var = fo6Var.f;
                cp6 cp6Var = fo6Var.v0;
                if (cp6Var.B1()) {
                    bm.x1(fo6Var);
                } else if (b2 != 3 && (ym2VarArr = lm2Var.f) != null) {
                    for (int length = ym2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            ym2 ym2Var = lm2Var.f[length];
                            ym2Var.setSelection(ym2Var.length());
                            cp6Var.W1(lm2Var.f[length]);
                        }
                    }
                }
                cd9 cd9Var = fo6Var.a;
                if (cd9Var != null) {
                    cd9Var.start();
                }
                if (b2 == 15) {
                    fd9Var.getAnimatedDrawable().J(0, false, false);
                    fd9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                bm.g3(new rn6(fo6Var, (byte) 6));
                break;
            case 2:
                mm6 mm6Var = fo6Var.x;
                fo6Var.t0 = false;
                while (true) {
                    ym2[] ym2VarArr2 = fo6Var.f.f;
                    if (i < ym2VarArr2.length) {
                        ym2VarArr2[i].B(0.0f);
                        i++;
                    } else if (mm6Var.getCurrentView() != (fo6Var.i0 == 15 ? fo6Var.G : fo6Var.E)) {
                        mm6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                bm.g3(new rn6(fo6Var, (byte) 4));
                break;
            case 4:
                fd9 fd9Var2 = fo6Var.s;
                fd9Var2.setAutoRepeat(true);
                cd9 cd9Var2 = fo6Var.R;
                cd9Var2.J(0, false, false);
                cd9Var2.G(1);
                fd9Var2.setAnimation(cd9Var2);
                fd9Var2.d();
                break;
            case 5:
                byte b3 = 2;
                try {
                    fo6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fo6Var.getContext());
                String M0 = wi6.M0(2131742172, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.a0(null, null, 2131752509, m0c.k(new StringBuilder("+"), fo6Var.d, mh8.g()));
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                deVar.setOnDismissListener(new bo6(fo6Var, b3));
                alertDialog$Builder.o();
                break;
            case 6:
                cd9 cd9Var3 = fo6Var.S;
                cd9Var3.s0 = new rn6(fo6Var, (byte) 8);
                fd9 fd9Var3 = fo6Var.s;
                fd9Var3.setAutoRepeat(false);
                cd9Var3.J(0, false, false);
                fd9Var3.setAnimation(cd9Var3);
                fd9Var3.d();
                break;
            case 7:
                fo6Var.postDelayed(new rn6(fo6Var, (byte) 9), 150L);
                break;
            case 8:
                bm.g3(new rn6(fo6Var, (byte) 10));
                break;
            case 9:
                lm2 lm2Var2 = fo6Var.f;
                lm2Var2.e = false;
                lm2Var2.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr3 = lm2Var2.f;
                    if (i >= ym2VarArr3.length) {
                        break;
                    } else {
                        ym2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                fd9 fd9Var4 = fo6Var.s;
                fd9Var4.setAutoRepeat(false);
                fd9Var4.setAnimation(fo6Var.a);
                break;
        }
    }
}
