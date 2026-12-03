// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;

    public /* synthetic */ jk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fm2[] fm2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = wk6Var.H;
                rl2 rl2Var = wk6Var.f;
                byte b3 = wk6Var.i0;
                if (b3 != 3 && (fm2VarArr = rl2Var.f) != null) {
                    for (int length = fm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || rl2Var.f[length].length() != 0) {
                            rl2Var.f[length].requestFocus();
                            fm2 fm2Var = rl2Var.f[length];
                            fm2Var.setSelection(fm2Var.length());
                            wk6Var.v0.M1(rl2Var.f[length]);
                        }
                    }
                }
                l79 l79Var = wk6Var.a;
                if (l79Var != null) {
                    l79Var.start();
                }
                if (b3 == 15) {
                    o79Var.getAnimatedDrawable().J(0, false, false);
                    o79Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                pl.e3(new jk6(wk6Var, (byte) 6));
                break;
            case 2:
                fj6 fj6Var = wk6Var.x;
                wk6Var.t0 = false;
                while (true) {
                    fm2[] fm2VarArr2 = wk6Var.f.f;
                    if (i < fm2VarArr2.length) {
                        fm2VarArr2[i].B(0.0f);
                        i++;
                    } else if (fj6Var.getCurrentView() != (wk6Var.i0 == 15 ? wk6Var.G : wk6Var.E)) {
                        fj6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                pl.e3(new jk6(wk6Var, (byte) 4));
                break;
            case 4:
                o79 o79Var2 = wk6Var.s;
                o79Var2.setAutoRepeat(true);
                l79 l79Var2 = wk6Var.R;
                l79Var2.J(0, false, false);
                l79Var2.G(1);
                o79Var2.setAnimation(l79Var2);
                o79Var2.d();
                break;
            case 5:
                try {
                    wk6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wk6Var.getContext());
                String M0 = qf6.M0(2131742340, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.a0(null, null, 2131752507, zzb.k(new StringBuilder("+"), wk6Var.d, fc8.g()));
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                qdVar.setOnDismissListener(new rk6(wk6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                l79 l79Var3 = wk6Var.S;
                l79Var3.u0 = new jk6(wk6Var, (byte) 8);
                o79 o79Var3 = wk6Var.s;
                o79Var3.setAutoRepeat(false);
                l79Var3.J(0, false, false);
                o79Var3.setAnimation(l79Var3);
                o79Var3.d();
                break;
            case 7:
                wk6Var.postDelayed(new jk6(wk6Var, (byte) 9), 150L);
                break;
            case 8:
                pl.e3(new jk6(wk6Var, (byte) 10));
                break;
            case 9:
                rl2 rl2Var2 = wk6Var.f;
                rl2Var2.e = false;
                rl2Var2.f[0].requestFocus();
                while (true) {
                    fm2[] fm2VarArr3 = rl2Var2.f;
                    if (i >= fm2VarArr3.length) {
                        break;
                    } else {
                        fm2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                o79 o79Var4 = wk6Var.s;
                o79Var4.setAutoRepeat(false);
                o79Var4.setAnimation(wk6Var.a);
                break;
        }
    }
}
