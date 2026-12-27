// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ gf8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                rg8Var.f = true;
                rg8Var.P.callOnClick();
                rg8Var.f = false;
                break;
            case 1:
                rg8Var.W0 = (byte) 2;
                rg8Var.O1();
                break;
            case 2:
                rg8Var.e1();
                break;
            case 3:
                rg8Var.W0 = (byte) 3;
                rg8Var.O1();
                break;
            case 4:
                rg8Var.W0 = (byte) 1;
                rg8Var.O1();
                break;
            case 5:
                rg8Var.W0 = (byte) 4;
                rg8Var.O1();
                break;
            case 6:
                if (rg8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    id1 id1Var = new id1(0);
                    id1Var.R = new al3(rg8Var, (byte) 26);
                    rg8Var.presentFragment(id1Var);
                    break;
                } else {
                    rg8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 7:
                rg8Var.W0 = (byte) 0;
                rg8Var.O1();
                break;
            case 8:
                rg8Var.W0 = (byte) 4;
                rg8Var.O1();
                break;
            case 9:
                rg8Var.N1();
                break;
            case 10:
                rg8Var.e1();
                break;
            case 11:
                rg8Var.B1();
                break;
            case 12:
                rg8Var.A1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg8Var.getParentActivity());
                String M0 = oo6.M0(2131743681, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131743682, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new kf8(rg8Var, (byte) 5));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                rg8Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    break;
                }
                break;
            case 14:
                rg8Var.N1();
                break;
            case 15:
                rg8Var.D1();
                break;
            default:
                rg8Var.f = true;
                rg8Var.P.callOnClick();
                rg8Var.f = false;
                break;
        }
    }
}
