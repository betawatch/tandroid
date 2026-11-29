// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;

    public /* synthetic */ hi6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl2[] vl2VarArr;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                t49 t49Var = vi6Var.H;
                il2 il2Var = vi6Var.f;
                byte b3 = vi6Var.i0;
                if (b3 != 3 && (vl2VarArr = il2Var.f) != null) {
                    for (int length = vl2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || il2Var.f[length].length() != 0) {
                            il2Var.f[length].requestFocus();
                            vl2 vl2Var = il2Var.f[length];
                            vl2Var.setSelection(vl2Var.length());
                            vi6Var.v0.M1(il2Var.f[length]);
                        }
                    }
                }
                q49 q49Var = vi6Var.a;
                if (q49Var != null) {
                    q49Var.start();
                }
                if (b3 == 15) {
                    t49Var.getAnimatedDrawable().I(0, false, false);
                    t49Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                hm.c3(new hi6(vi6Var, (byte) 6));
                break;
            case 2:
                ch6 ch6Var = vi6Var.x;
                vi6Var.t0 = false;
                while (true) {
                    vl2[] vl2VarArr2 = vi6Var.f.f;
                    if (i < vl2VarArr2.length) {
                        vl2VarArr2[i].A(0.0f);
                        i++;
                    } else if (ch6Var.getCurrentView() != (vi6Var.i0 == 15 ? vi6Var.G : vi6Var.E)) {
                        ch6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                hm.c3(new hi6(vi6Var, (byte) 4));
                break;
            case 4:
                t49 t49Var2 = vi6Var.s;
                t49Var2.setAutoRepeat(true);
                q49 q49Var2 = vi6Var.R;
                q49Var2.I(0, false, false);
                q49Var2.F(1);
                t49Var2.setAnimation(q49Var2);
                t49Var2.d();
                break;
            case 5:
                try {
                    vi6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getContext());
                String M0 = nd6.M0(2131742397, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.a0(null, null, 2131752483, yqb.k(new StringBuilder("+"), vi6Var.d, o98.f()));
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                ieVar.setOnDismissListener(new pi6(vi6Var, b2));
                alertDialog$Builder.o();
                break;
            case 6:
                q49 q49Var3 = vi6Var.S;
                q49Var3.u0 = new hi6(vi6Var, (byte) 8);
                t49 t49Var3 = vi6Var.s;
                t49Var3.setAutoRepeat(false);
                q49Var3.I(0, false, false);
                t49Var3.setAnimation(q49Var3);
                t49Var3.d();
                break;
            case 7:
                vi6Var.postDelayed(new hi6(vi6Var, (byte) 9), 150L);
                break;
            case 8:
                hm.c3(new hi6(vi6Var, (byte) 10));
                break;
            case 9:
                il2 il2Var2 = vi6Var.f;
                il2Var2.e = false;
                il2Var2.f[0].requestFocus();
                while (true) {
                    vl2[] vl2VarArr3 = il2Var2.f;
                    if (i >= vl2VarArr3.length) {
                        break;
                    } else {
                        vl2VarArr3[i].A(0.0f);
                        i++;
                    }
                }
            default:
                t49 t49Var4 = vi6Var.s;
                t49Var4.setAutoRepeat(false);
                t49Var4.setAnimation(vi6Var.a);
                break;
        }
    }
}
