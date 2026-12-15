// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ h88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                r98Var.T0 = (byte) 2;
                r98Var.H1();
                break;
            case 1:
                r98Var.X0();
                break;
            case 2:
                r98Var.T0 = (byte) 3;
                r98Var.H1();
                break;
            case 3:
                r98Var.T0 = (byte) 1;
                r98Var.H1();
                break;
            case 4:
                r98Var.T0 = (byte) 4;
                r98Var.H1();
                break;
            case 5:
                if (r98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    zb1 zb1Var = new zb1(0);
                    zb1Var.O = new xl4(r98Var, (byte) 23);
                    r98Var.presentFragment(zb1Var);
                    break;
                } else {
                    r98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                r98Var.f = true;
                r98Var.M.callOnClick();
                r98Var.f = false;
                break;
            case 7:
                r98Var.T0 = (byte) 0;
                r98Var.H1();
                break;
            case 8:
                r98Var.T0 = (byte) 4;
                r98Var.H1();
                break;
            case 9:
                r98Var.X0();
                break;
            case 10:
                r98Var.u1();
                break;
            case 11:
                r98Var.t1();
                break;
            case 12:
                r98Var.G1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r98Var.getParentActivity());
                String M0 = hi6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131743789, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new j88(r98Var, (byte) 5));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                r98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
                    break;
                }
                break;
            case 14:
                r98Var.G1();
                break;
            case 15:
                r98Var.w1();
                break;
            default:
                r98Var.f = true;
                r98Var.M.callOnClick();
                r98Var.f = false;
                break;
        }
    }
}
