// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ l88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 5;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.f = true;
                u98Var.P.callOnClick();
                u98Var.f = false;
                break;
            case 1:
                u98Var.W0 = (byte) 2;
                u98Var.O1();
                break;
            case 2:
                u98Var.e1();
                break;
            case 3:
                u98Var.W0 = (byte) 3;
                u98Var.O1();
                break;
            case 4:
                u98Var.W0 = (byte) 1;
                u98Var.O1();
                break;
            case 5:
                u98Var.W0 = (byte) 4;
                u98Var.O1();
                break;
            case 6:
                if (u98Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    bc1 bc1Var = new bc1(0);
                    bc1Var.R = new p77(u98Var, (byte) 5);
                    u98Var.presentFragment(bc1Var);
                    break;
                } else {
                    u98Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 7:
                u98Var.W0 = (byte) 0;
                u98Var.O1();
                break;
            case 8:
                u98Var.W0 = (byte) 4;
                u98Var.O1();
                break;
            case 9:
                u98Var.N1();
                break;
            case 10:
                u98Var.e1();
                break;
            case 11:
                u98Var.B1();
                break;
            case 12:
                u98Var.A1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                String M0 = ki6.M0(2131743681, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131743682, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new p88(u98Var, b2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                u98Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    break;
                }
                break;
            case 14:
                u98Var.N1();
                break;
            case 15:
                u98Var.D1();
                break;
            default:
                u98Var.f = true;
                u98Var.P.callOnClick();
                u98Var.f = false;
                break;
        }
    }
}
