// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class da8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb8 b;

    public /* synthetic */ da8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 5;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                mb8Var.f = true;
                mb8Var.P.callOnClick();
                mb8Var.f = false;
                break;
            case 1:
                mb8Var.W0 = (byte) 2;
                mb8Var.O1();
                break;
            case 2:
                mb8Var.e1();
                break;
            case 3:
                mb8Var.W0 = (byte) 3;
                mb8Var.O1();
                break;
            case 4:
                mb8Var.W0 = (byte) 1;
                mb8Var.O1();
                break;
            case 5:
                mb8Var.W0 = (byte) 4;
                mb8Var.O1();
                break;
            case 6:
                if (mb8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    cc1 cc1Var = new cc1(0);
                    cc1Var.R = new v87(mb8Var, (byte) 5);
                    mb8Var.presentFragment(cc1Var);
                    break;
                } else {
                    mb8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 7:
                mb8Var.W0 = (byte) 0;
                mb8Var.O1();
                break;
            case 8:
                mb8Var.W0 = (byte) 4;
                mb8Var.O1();
                break;
            case 9:
                mb8Var.N1();
                break;
            case 10:
                mb8Var.e1();
                break;
            case 11:
                mb8Var.B1();
                break;
            case 12:
                mb8Var.A1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                String M0 = fj6.M0(2131743647, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131743648, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new ha8(mb8Var, b2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                mb8Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    break;
                }
                break;
            case 14:
                mb8Var.N1();
                break;
            case 15:
                mb8Var.D1();
                break;
            default:
                mb8Var.f = true;
                mb8Var.P.callOnClick();
                mb8Var.f = false;
                break;
        }
    }
}
