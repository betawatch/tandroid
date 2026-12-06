// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j68 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r78 b;

    public /* synthetic */ j68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                r78Var.T0 = (byte) 2;
                r78Var.G1();
                break;
            case 1:
                r78Var.W0();
                break;
            case 2:
                r78Var.T0 = (byte) 3;
                r78Var.G1();
                break;
            case 3:
                r78Var.T0 = (byte) 1;
                r78Var.G1();
                break;
            case 4:
                r78Var.T0 = (byte) 4;
                r78Var.G1();
                break;
            case 5:
                if (r78Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    rb1 rb1Var = new rb1(0);
                    rb1Var.O = new xu4(r78Var, (byte) 19);
                    r78Var.presentFragment(rb1Var);
                    break;
                } else {
                    r78Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                r78Var.f = true;
                r78Var.M.callOnClick();
                r78Var.f = false;
                break;
            case 7:
                r78Var.T0 = (byte) 0;
                r78Var.G1();
                break;
            case 8:
                r78Var.T0 = (byte) 4;
                r78Var.G1();
                break;
            case 9:
                r78Var.W0();
                break;
            case 10:
                r78Var.t1();
                break;
            case 11:
                r78Var.s1();
                break;
            case 12:
                r78Var.F1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                String M0 = fg6.M0(2131743827, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131743828, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new l68(r78Var, (byte) 5));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                r78Var.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    break;
                }
                break;
            case 14:
                r78Var.F1();
                break;
            case 15:
                r78Var.v1();
                break;
            default:
                r78Var.f = true;
                r78Var.M.callOnClick();
                r78Var.f = false;
                break;
        }
    }
}
