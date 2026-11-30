// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r18 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ r18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                z28Var.T0 = (byte) 2;
                z28Var.F1();
                break;
            case 1:
                z28Var.V0();
                break;
            case 2:
                z28Var.T0 = (byte) 3;
                z28Var.F1();
                break;
            case 3:
                z28Var.T0 = (byte) 1;
                z28Var.F1();
                break;
            case 4:
                z28Var.T0 = (byte) 4;
                z28Var.F1();
                break;
            case 5:
                if (z28Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    na1 na1Var = new na1(0);
                    na1Var.O = new hk4(z28Var, (byte) 23);
                    z28Var.presentFragment(na1Var);
                    break;
                } else {
                    z28Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                z28Var.f = true;
                z28Var.M.callOnClick();
                z28Var.f = false;
                break;
            case 7:
                z28Var.T0 = (byte) 0;
                z28Var.F1();
                break;
            case 8:
                z28Var.T0 = (byte) 4;
                z28Var.F1();
                break;
            case 9:
                z28Var.V0();
                break;
            case 10:
                z28Var.s1();
                break;
            case 11:
                z28Var.r1();
                break;
            case 12:
                z28Var.E1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                String M0 = sc6.M0(2131743877, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131743878, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new t18(z28Var, (byte) 5));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                z28Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                    break;
                }
                break;
            case 14:
                z28Var.E1();
                break;
            case 15:
                z28Var.u1();
                break;
            default:
                z28Var.f = true;
                z28Var.M.callOnClick();
                z28Var.f = false;
                break;
        }
    }
}
