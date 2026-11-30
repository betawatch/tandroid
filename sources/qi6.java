// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;

    public /* synthetic */ qi6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yk2[] yk2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                s59 s59Var = dj6Var.H;
                kk2 kk2Var = dj6Var.f;
                byte b3 = dj6Var.i0;
                if (b3 != 3 && (yk2VarArr = kk2Var.f) != null) {
                    for (int length = yk2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || kk2Var.f[length].length() != 0) {
                            kk2Var.f[length].requestFocus();
                            yk2 yk2Var = kk2Var.f[length];
                            yk2Var.setSelection(yk2Var.length());
                            dj6Var.v0.L1(kk2Var.f[length]);
                        }
                    }
                }
                p59 p59Var = dj6Var.a;
                if (p59Var != null) {
                    p59Var.start();
                }
                if (b3 == 15) {
                    s59Var.getAnimatedDrawable().I(0, false, false);
                    s59Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                hl.d3(new qi6(dj6Var, (byte) 6));
                break;
            case 2:
                mh6 mh6Var = dj6Var.x;
                dj6Var.t0 = false;
                while (true) {
                    yk2[] yk2VarArr2 = dj6Var.f.f;
                    if (i < yk2VarArr2.length) {
                        yk2VarArr2[i].A(0.0f);
                        i++;
                    } else if (mh6Var.getCurrentView() != (dj6Var.i0 == 15 ? dj6Var.G : dj6Var.E)) {
                        mh6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                hl.d3(new qi6(dj6Var, (byte) 4));
                break;
            case 4:
                s59 s59Var2 = dj6Var.s;
                s59Var2.setAutoRepeat(true);
                p59 p59Var2 = dj6Var.R;
                p59Var2.I(0, false, false);
                p59Var2.F(1);
                s59Var2.setAnimation(p59Var2);
                s59Var2.d();
                break;
            case 5:
                try {
                    dj6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dj6Var.getContext());
                String M0 = xd6.M0(2131742348, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.a0(null, null, 2131752507, irb.l(new StringBuilder("+"), dj6Var.d, ka8.f()));
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                idVar.setOnDismissListener(new yi6(dj6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                p59 p59Var3 = dj6Var.S;
                p59Var3.u0 = new qi6(dj6Var, (byte) 8);
                s59 s59Var3 = dj6Var.s;
                s59Var3.setAutoRepeat(false);
                p59Var3.I(0, false, false);
                s59Var3.setAnimation(p59Var3);
                s59Var3.d();
                break;
            case 7:
                dj6Var.postDelayed(new qi6(dj6Var, (byte) 9), 150L);
                break;
            case 8:
                hl.d3(new qi6(dj6Var, (byte) 10));
                break;
            case 9:
                kk2 kk2Var2 = dj6Var.f;
                kk2Var2.e = false;
                kk2Var2.f[0].requestFocus();
                while (true) {
                    yk2[] yk2VarArr3 = kk2Var2.f;
                    if (i >= yk2VarArr3.length) {
                        break;
                    } else {
                        yk2VarArr3[i].A(0.0f);
                        i++;
                    }
                }
            default:
                s59 s59Var4 = dj6Var.s;
                s59Var4.setAutoRepeat(false);
                s59Var4.setAnimation(dj6Var.a);
                break;
        }
    }
}
