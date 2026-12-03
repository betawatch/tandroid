// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r48 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a68 b;

    public /* synthetic */ r48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                a68Var.T0 = (byte) 2;
                a68Var.G1();
                break;
            case 1:
                a68Var.W0();
                break;
            case 2:
                a68Var.T0 = (byte) 3;
                a68Var.G1();
                break;
            case 3:
                a68Var.T0 = (byte) 1;
                a68Var.G1();
                break;
            case 4:
                a68Var.T0 = (byte) 4;
                a68Var.G1();
                break;
            case 5:
                if (a68Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    lb1 lb1Var = new lb1(0);
                    lb1Var.O = new bo4(a68Var, (byte) 23);
                    a68Var.presentFragment(lb1Var);
                    break;
                } else {
                    a68Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                a68Var.f = true;
                a68Var.M.callOnClick();
                a68Var.f = false;
                break;
            case 7:
                a68Var.T0 = (byte) 0;
                a68Var.G1();
                break;
            case 8:
                a68Var.T0 = (byte) 4;
                a68Var.G1();
                break;
            case 9:
                a68Var.W0();
                break;
            case 10:
                a68Var.t1();
                break;
            case 11:
                a68Var.s1();
                break;
            case 12:
                a68Var.F1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
                String M0 = of6.M0(2131743871, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131743872, null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new t48(a68Var, (byte) 5));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                a68Var.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    break;
                }
                break;
            case 14:
                a68Var.F1();
                break;
            case 15:
                a68Var.v1();
                break;
            default:
                a68Var.f = true;
                a68Var.M.callOnClick();
                a68Var.f = false;
                break;
        }
    }
}
