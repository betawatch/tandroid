// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b48 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ b48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                j58Var.T0 = (byte) 2;
                j58Var.F1();
                break;
            case 1:
                j58Var.V0();
                break;
            case 2:
                j58Var.T0 = (byte) 3;
                j58Var.F1();
                break;
            case 3:
                j58Var.T0 = (byte) 1;
                j58Var.F1();
                break;
            case 4:
                j58Var.T0 = (byte) 4;
                j58Var.F1();
                break;
            case 5:
                if (j58Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    za1 za1Var = new za1(0);
                    za1Var.O = new uh4(j58Var, (byte) 25);
                    j58Var.presentFragment(za1Var);
                    break;
                } else {
                    j58Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                j58Var.f = true;
                j58Var.M.callOnClick();
                j58Var.f = false;
                break;
            case 7:
                j58Var.T0 = (byte) 0;
                j58Var.F1();
                break;
            case 8:
                j58Var.T0 = (byte) 4;
                j58Var.F1();
                break;
            case 9:
                j58Var.V0();
                break;
            case 10:
                j58Var.s1();
                break;
            case 11:
                j58Var.r1();
                break;
            case 12:
                j58Var.E1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                String M0 = ve6.M0(2131743877, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131743878, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new d48(j58Var, (byte) 5));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                j58Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
                    break;
                }
                break;
            case 14:
                j58Var.E1();
                break;
            case 15:
                j58Var.u1();
                break;
            default:
                j58Var.f = true;
                j58Var.M.callOnClick();
                j58Var.f = false;
                break;
        }
    }
}
