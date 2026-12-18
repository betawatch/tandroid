// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg8 b;

    public /* synthetic */ af8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                if (lg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g23 g23Var = new g23(null, false);
                        g23Var.r = new mt6(lg8Var, view, (byte) 17);
                        lg8Var.presentFragment(g23Var);
                    }
                    break;
                }
                break;
            case 1:
                if (lg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                        String M0 = on6.M0(2131747072, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{on6.M0(2131747114, null), on6.M0(2131747175, null)}, new i40(lg8Var, b3));
                        alertDialog$Builder.j(on6.M0(2131752564, null), null);
                        lg8Var.showDialog(eeVar);
                    }
                    break;
                }
                break;
            case 2:
                if (lg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g23 g23Var2 = new g23(null, false);
                        g23Var2.r = new bf8(lg8Var, b2);
                        lg8Var.presentFragment(g23Var2);
                    }
                    break;
                }
                break;
            default:
                if (lg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g23 g23Var3 = new g23(null, false);
                        g23Var3.r = new bf8(lg8Var, b3);
                        lg8Var.presentFragment(g23Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
