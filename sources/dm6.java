// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;

    public /* synthetic */ dm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nm2[] nm2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                ca9 ca9Var = qm6Var.H;
                zl2 zl2Var = qm6Var.f;
                byte b3 = qm6Var.i0;
                if (b3 != 3 && (nm2VarArr = zl2Var.f) != null) {
                    for (int length = nm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || zl2Var.f[length].length() != 0) {
                            zl2Var.f[length].requestFocus();
                            nm2 nm2Var = zl2Var.f[length];
                            nm2Var.setSelection(nm2Var.length());
                            qm6Var.v0.O1(zl2Var.f[length]);
                        }
                    }
                }
                z99 z99Var = qm6Var.a;
                if (z99Var != null) {
                    z99Var.start();
                }
                if (b3 == 15) {
                    ca9Var.getAnimatedDrawable().J(0, false, false);
                    ca9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                am.f3(new dm6(qm6Var, (byte) 6));
                break;
            case 2:
                yk6 yk6Var = qm6Var.x;
                qm6Var.t0 = false;
                while (true) {
                    nm2[] nm2VarArr2 = qm6Var.f.f;
                    if (i < nm2VarArr2.length) {
                        nm2VarArr2[i].B(0.0f);
                        i++;
                    } else if (yk6Var.getCurrentView() != (qm6Var.i0 == 15 ? qm6Var.G : qm6Var.E)) {
                        yk6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                am.f3(new dm6(qm6Var, (byte) 4));
                break;
            case 4:
                ca9 ca9Var2 = qm6Var.s;
                ca9Var2.setAutoRepeat(true);
                z99 z99Var2 = qm6Var.R;
                z99Var2.J(0, false, false);
                z99Var2.G(1);
                ca9Var2.setAnimation(z99Var2);
                ca9Var2.d();
                break;
            case 5:
                try {
                    qm6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qm6Var.getContext());
                String M0 = jh6.M0(2131742275, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.a0(null, null, 2131752509, gwb.k(new StringBuilder("+"), qm6Var.d, qe8.g()));
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                ceVar.setOnDismissListener(new mm6(qm6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                z99 z99Var3 = qm6Var.S;
                z99Var3.u0 = new dm6(qm6Var, (byte) 8);
                ca9 ca9Var3 = qm6Var.s;
                ca9Var3.setAutoRepeat(false);
                z99Var3.J(0, false, false);
                ca9Var3.setAnimation(z99Var3);
                ca9Var3.d();
                break;
            case 7:
                qm6Var.postDelayed(new dm6(qm6Var, (byte) 9), 150L);
                break;
            case 8:
                am.f3(new dm6(qm6Var, (byte) 10));
                break;
            case 9:
                zl2 zl2Var2 = qm6Var.f;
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
                ca9 ca9Var4 = qm6Var.s;
                ca9Var4.setAutoRepeat(false);
                ca9Var4.setAnimation(qm6Var.a);
                break;
        }
    }
}
