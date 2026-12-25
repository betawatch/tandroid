// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ nf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                wg8Var.W0 = (byte) 2;
                wg8Var.O1();
                break;
            case 1:
                wg8Var.e1();
                break;
            case 2:
                wg8Var.W0 = (byte) 3;
                wg8Var.O1();
                break;
            case 3:
                wg8Var.W0 = (byte) 1;
                wg8Var.O1();
                break;
            case 4:
                wg8Var.W0 = (byte) 4;
                wg8Var.O1();
                break;
            case 5:
                if (wg8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    nd1 nd1Var = new nd1(0);
                    nd1Var.R = new ci3(wg8Var);
                    wg8Var.presentFragment(nd1Var);
                    break;
                } else {
                    wg8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                wg8Var.f = true;
                wg8Var.P.callOnClick();
                wg8Var.f = false;
                break;
            case 7:
                wg8Var.W0 = (byte) 0;
                wg8Var.O1();
                break;
            case 8:
                wg8Var.W0 = (byte) 4;
                wg8Var.O1();
                break;
            case 9:
                wg8Var.e1();
                break;
            case 10:
                wg8Var.B1();
                break;
            case 11:
                wg8Var.A1();
                break;
            case 12:
                wg8Var.N1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                String M0 = uo6.M0(2131743681, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131743682, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new pf8(wg8Var, (byte) 5));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                wg8Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                    break;
                }
                break;
            case 14:
                wg8Var.N1();
                break;
            case 15:
                wg8Var.D1();
                break;
            default:
                wg8Var.f = true;
                wg8Var.P.callOnClick();
                wg8Var.f = false;
                break;
        }
    }
}
