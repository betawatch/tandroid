// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;

    public /* synthetic */ bn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zm2[] zm2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                gb9 gb9Var = on6Var.H;
                lm2 lm2Var = on6Var.f;
                byte b3 = on6Var.i0;
                if (b3 != 3 && (zm2VarArr = lm2Var.f) != null) {
                    for (int length = zm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            zm2 zm2Var = lm2Var.f[length];
                            zm2Var.setSelection(zm2Var.length());
                            on6Var.v0.O1(lm2Var.f[length]);
                        }
                    }
                }
                db9 db9Var = on6Var.a;
                if (db9Var != null) {
                    db9Var.start();
                }
                if (b3 == 15) {
                    gb9Var.getAnimatedDrawable().J(0, false, false);
                    gb9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                bm.f3(new bn6(on6Var, (byte) 6));
                break;
            case 2:
                wl6 wl6Var = on6Var.x;
                on6Var.t0 = false;
                while (true) {
                    zm2[] zm2VarArr2 = on6Var.f.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else if (wl6Var.getCurrentView() != (on6Var.i0 == 15 ? on6Var.G : on6Var.E)) {
                        wl6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                bm.f3(new bn6(on6Var, (byte) 4));
                break;
            case 4:
                gb9 gb9Var2 = on6Var.s;
                gb9Var2.setAutoRepeat(true);
                db9 db9Var2 = on6Var.R;
                db9Var2.J(0, false, false);
                db9Var2.G(1);
                gb9Var2.setAnimation(db9Var2);
                gb9Var2.d();
                break;
            case 5:
                try {
                    on6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(on6Var.getContext());
                String M0 = hi6.M0(2131742255, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.a0(null, null, 2131752509, j4c.k(new StringBuilder("+"), on6Var.d, vf8.g()));
                alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                deVar.setOnDismissListener(new jn6(on6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                db9 db9Var3 = on6Var.S;
                db9Var3.u0 = new bn6(on6Var, (byte) 8);
                gb9 gb9Var3 = on6Var.s;
                gb9Var3.setAutoRepeat(false);
                db9Var3.J(0, false, false);
                gb9Var3.setAnimation(db9Var3);
                gb9Var3.d();
                break;
            case 7:
                on6Var.postDelayed(new bn6(on6Var, (byte) 9), 150L);
                break;
            case 8:
                bm.f3(new bn6(on6Var, (byte) 10));
                break;
            case 9:
                lm2 lm2Var2 = on6Var.f;
                lm2Var2.e = false;
                lm2Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = lm2Var2.f;
                    if (i >= zm2VarArr3.length) {
                        break;
                    } else {
                        zm2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                gb9 gb9Var4 = on6Var.s;
                gb9Var4.setAutoRepeat(false);
                gb9Var4.setAnimation(on6Var.a);
                break;
        }
    }
}
