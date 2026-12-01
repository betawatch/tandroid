// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c48 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l58 b;

    public /* synthetic */ c48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                l58Var.T0 = (byte) 2;
                l58Var.G1();
                break;
            case 1:
                l58Var.W0();
                break;
            case 2:
                l58Var.T0 = (byte) 3;
                l58Var.G1();
                break;
            case 3:
                l58Var.T0 = (byte) 1;
                l58Var.G1();
                break;
            case 4:
                l58Var.T0 = (byte) 4;
                l58Var.G1();
                break;
            case 5:
                if (l58Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    za1 za1Var = new za1(0);
                    za1Var.O = new th4(l58Var, (byte) 25);
                    l58Var.presentFragment(za1Var);
                    break;
                } else {
                    l58Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                l58Var.f = true;
                l58Var.M.callOnClick();
                l58Var.f = false;
                break;
            case 7:
                l58Var.T0 = (byte) 0;
                l58Var.G1();
                break;
            case 8:
                l58Var.T0 = (byte) 4;
                l58Var.G1();
                break;
            case 9:
                l58Var.W0();
                break;
            case 10:
                l58Var.t1();
                break;
            case 11:
                l58Var.s1();
                break;
            case 12:
                l58Var.F1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l58Var.getParentActivity());
                String M0 = ue6.M0(2131743875, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131743876, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new e48(l58Var, (byte) 5));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                l58Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
                    break;
                }
                break;
            case 14:
                l58Var.F1();
                break;
            case 15:
                l58Var.v1();
                break;
            default:
                l58Var.f = true;
                l58Var.M.callOnClick();
                l58Var.f = false;
                break;
        }
    }
}
