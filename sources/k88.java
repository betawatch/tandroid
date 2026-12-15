// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ k88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.T0 = (byte) 2;
                u98Var.H1();
                break;
            case 1:
                u98Var.X0();
                break;
            case 2:
                u98Var.T0 = (byte) 3;
                u98Var.H1();
                break;
            case 3:
                u98Var.T0 = (byte) 1;
                u98Var.H1();
                break;
            case 4:
                u98Var.T0 = (byte) 4;
                u98Var.H1();
                break;
            case 5:
                if (u98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    zb1 zb1Var = new zb1(0);
                    zb1Var.O = new yl4(u98Var, (byte) 23);
                    u98Var.presentFragment(zb1Var);
                    break;
                } else {
                    u98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                u98Var.f = true;
                u98Var.M.callOnClick();
                u98Var.f = false;
                break;
            case 7:
                u98Var.T0 = (byte) 0;
                u98Var.H1();
                break;
            case 8:
                u98Var.T0 = (byte) 4;
                u98Var.H1();
                break;
            case 9:
                u98Var.X0();
                break;
            case 10:
                u98Var.u1();
                break;
            case 11:
                u98Var.t1();
                break;
            case 12:
                u98Var.G1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                String M0 = ki6.M0(2131743788, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131743789, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new m88(u98Var, (byte) 5));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                u98Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                    break;
                }
                break;
            case 14:
                u98Var.G1();
                break;
            case 15:
                u98Var.w1();
                break;
            default:
                u98Var.f = true;
                u98Var.M.callOnClick();
                u98Var.f = false;
                break;
        }
    }
}
