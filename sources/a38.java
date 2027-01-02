// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a38 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ a38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                i48Var.f = true;
                i48Var.P.callOnClick();
                i48Var.f = false;
                break;
            case 1:
                i48Var.W0 = (byte) 2;
                i48Var.O1();
                break;
            case 2:
                i48Var.e1();
                break;
            case 3:
                i48Var.W0 = (byte) 3;
                i48Var.O1();
                break;
            case 4:
                i48Var.W0 = (byte) 1;
                i48Var.O1();
                break;
            case 5:
                i48Var.W0 = (byte) 4;
                i48Var.O1();
                break;
            case 6:
                if (i48Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    hb1 hb1Var = new hb1(0);
                    hb1Var.R = new kg4(i48Var);
                    i48Var.presentFragment(hb1Var);
                    break;
                } else {
                    i48Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 7:
                i48Var.W0 = (byte) 0;
                i48Var.O1();
                break;
            case 8:
                i48Var.W0 = (byte) 4;
                i48Var.O1();
                break;
            case 9:
                i48Var.N1();
                break;
            case 10:
                i48Var.e1();
                break;
            case 11:
                i48Var.B1();
                break;
            case 12:
                i48Var.A1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                String M0 = md6.M0(2131743583, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131743584, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new e38(i48Var, (byte) 5));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                i48Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    break;
                }
                break;
            case 14:
                i48Var.N1();
                break;
            case 15:
                i48Var.D1();
                break;
            default:
                i48Var.f = true;
                i48Var.P.callOnClick();
                i48Var.f = false;
                break;
        }
    }
}
