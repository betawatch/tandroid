// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q58 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;

    public /* synthetic */ q58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                x68Var.f = true;
                x68Var.P.callOnClick();
                x68Var.f = false;
                break;
            case 1:
                x68Var.W0 = (byte) 2;
                x68Var.O1();
                break;
            case 2:
                x68Var.e1();
                break;
            case 3:
                x68Var.W0 = (byte) 3;
                x68Var.O1();
                break;
            case 4:
                x68Var.W0 = (byte) 1;
                x68Var.O1();
                break;
            case 5:
                x68Var.W0 = (byte) 4;
                x68Var.O1();
                break;
            case 6:
                if (x68Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    nb1 nb1Var = new nb1(0);
                    nb1Var.R = new lh3(x68Var, (byte) 29);
                    x68Var.presentFragment(nb1Var);
                    break;
                } else {
                    x68Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 7:
                x68Var.W0 = (byte) 0;
                x68Var.O1();
                break;
            case 8:
                x68Var.W0 = (byte) 4;
                x68Var.O1();
                break;
            case 9:
                x68Var.N1();
                break;
            case 10:
                x68Var.e1();
                break;
            case 11:
                x68Var.B1();
                break;
            case 12:
                x68Var.A1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                String M0 = rf6.M0(2131743645, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131743646, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new u58(x68Var, (byte) 5));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                x68Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    break;
                }
                break;
            case 14:
                x68Var.N1();
                break;
            case 15:
                x68Var.D1();
                break;
            default:
                x68Var.f = true;
                x68Var.P.callOnClick();
                x68Var.f = false;
                break;
        }
    }
}
