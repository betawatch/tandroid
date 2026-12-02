// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ s48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.T0 = (byte) 2;
                b68Var.G1();
                break;
            case 1:
                b68Var.W0();
                break;
            case 2:
                b68Var.T0 = (byte) 3;
                b68Var.G1();
                break;
            case 3:
                b68Var.T0 = (byte) 1;
                b68Var.G1();
                break;
            case 4:
                b68Var.T0 = (byte) 4;
                b68Var.G1();
                break;
            case 5:
                if (b68Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    lb1 lb1Var = new lb1(0);
                    lb1Var.O = new co4(b68Var, (byte) 23);
                    b68Var.presentFragment(lb1Var);
                    break;
                } else {
                    b68Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                b68Var.f = true;
                b68Var.M.callOnClick();
                b68Var.f = false;
                break;
            case 7:
                b68Var.T0 = (byte) 0;
                b68Var.G1();
                break;
            case 8:
                b68Var.T0 = (byte) 4;
                b68Var.G1();
                break;
            case 9:
                b68Var.W0();
                break;
            case 10:
                b68Var.t1();
                break;
            case 11:
                b68Var.s1();
                break;
            case 12:
                b68Var.F1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                String M0 = pf6.M0(2131743871, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131743872, null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new u48(b68Var, (byte) 5));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                b68Var.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                    break;
                }
                break;
            case 14:
                b68Var.F1();
                break;
            case 15:
                b68Var.v1();
                break;
            default:
                b68Var.f = true;
                b68Var.M.callOnClick();
                b68Var.f = false;
                break;
        }
    }
}
