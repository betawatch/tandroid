// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;

    public /* synthetic */ ut6(iu6 iu6Var, byte b) {
        this.a = b;
        this.b = iu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ep2[] ep2VarArr;
        byte b = this.a;
        int i = 0;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                yj9 yj9Var = iu6Var.K;
                byte b2 = iu6Var.l0;
                ro2 ro2Var = iu6Var.f;
                ev6 ev6Var = iu6Var.y0;
                if (ev6Var.I1()) {
                    cn.x1(iu6Var);
                } else if (b2 != 3 && (ep2VarArr = ro2Var.f) != null) {
                    for (int length = ep2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ro2Var.f[length].length() != 0) {
                            ro2Var.f[length].requestFocus();
                            ep2 ep2Var = ro2Var.f[length];
                            ep2Var.setSelection(ep2Var.length());
                            ev6Var.d2(ro2Var.f[length]);
                        }
                    }
                }
                vj9 vj9Var = iu6Var.a;
                if (vj9Var != null) {
                    vj9Var.start();
                }
                if (b2 == 15) {
                    yj9Var.getAnimatedDrawable().J(0, false, false);
                    yj9Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                cn.g3(new ut6(iu6Var, (byte) 6));
                break;
            case 2:
                ns6 ns6Var = iu6Var.x;
                iu6Var.w0 = false;
                while (true) {
                    ep2[] ep2VarArr2 = iu6Var.f.f;
                    if (i < ep2VarArr2.length) {
                        ep2VarArr2[i].B(0.0f);
                        i++;
                    } else if (ns6Var.getCurrentView() != (iu6Var.l0 == 15 ? iu6Var.J : iu6Var.H)) {
                        ns6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                cn.g3(new ut6(iu6Var, (byte) 4));
                break;
            case 4:
                yj9 yj9Var2 = iu6Var.s;
                yj9Var2.setAutoRepeat(true);
                vj9 vj9Var2 = iu6Var.U;
                vj9Var2.J(0, false, false);
                vj9Var2.G(1);
                yj9Var2.setAnimation(vj9Var2);
                yj9Var2.d();
                break;
            case 5:
                byte b3 = 2;
                try {
                    iu6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(iu6Var.getContext());
                String M0 = xo6.M0(2131742141, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.a0(null, null, 2131752477, xyb.j(new StringBuilder("+"), iu6Var.d, ao8.g()));
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                efVar.setOnDismissListener(new eu6(iu6Var, b3));
                alertDialog$Builder.o();
                break;
            case 6:
                vj9 vj9Var3 = iu6Var.V;
                vj9Var3.v0 = new ut6(iu6Var, (byte) 8);
                yj9 yj9Var3 = iu6Var.s;
                yj9Var3.setAutoRepeat(false);
                vj9Var3.J(0, false, false);
                yj9Var3.setAnimation(vj9Var3);
                yj9Var3.d();
                break;
            case 7:
                iu6Var.postDelayed(new ut6(iu6Var, (byte) 9), 150L);
                break;
            case 8:
                cn.g3(new ut6(iu6Var, (byte) 10));
                break;
            case 9:
                ro2 ro2Var2 = iu6Var.f;
                ro2Var2.e = false;
                ro2Var2.f[0].requestFocus();
                while (true) {
                    ep2[] ep2VarArr3 = ro2Var2.f;
                    if (i >= ep2VarArr3.length) {
                        break;
                    } else {
                        ep2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                yj9 yj9Var4 = iu6Var.s;
                yj9Var4.setAutoRepeat(false);
                yj9Var4.setAnimation(iu6Var.a);
                break;
        }
    }
}
