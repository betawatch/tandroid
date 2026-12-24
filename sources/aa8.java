// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ aa8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                jb8Var.T0 = (byte) 2;
                jb8Var.H1();
                break;
            case 1:
                jb8Var.X0();
                break;
            case 2:
                jb8Var.T0 = (byte) 3;
                jb8Var.H1();
                break;
            case 3:
                jb8Var.T0 = (byte) 1;
                jb8Var.H1();
                break;
            case 4:
                jb8Var.T0 = (byte) 4;
                jb8Var.H1();
                break;
            case 5:
                if (jb8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    wb1 wb1Var = new wb1(0);
                    wb1Var.O = new gm3(jb8Var, (byte) 26);
                    jb8Var.presentFragment(wb1Var);
                    break;
                } else {
                    jb8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                jb8Var.f = true;
                jb8Var.M.callOnClick();
                jb8Var.f = false;
                break;
            case 7:
                jb8Var.T0 = (byte) 0;
                jb8Var.H1();
                break;
            case 8:
                jb8Var.T0 = (byte) 4;
                jb8Var.H1();
                break;
            case 9:
                jb8Var.X0();
                break;
            case 10:
                jb8Var.u1();
                break;
            case 11:
                jb8Var.t1();
                break;
            case 12:
                jb8Var.G1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                String M0 = wi6.M0(2131743709, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131743710, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new ca8(jb8Var, (byte) 5));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                jb8Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    break;
                }
                break;
            case 14:
                jb8Var.G1();
                break;
            case 15:
                jb8Var.w1();
                break;
            default:
                jb8Var.f = true;
                jb8Var.M.callOnClick();
                jb8Var.f = false;
                break;
        }
    }
}
