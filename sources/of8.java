// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class of8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ of8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                if (wg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g33 g33Var = new g33(null, false);
                        g33Var.r = new tu6(wg8Var, view, (byte) 18);
                        wg8Var.presentFragment(g33Var);
                    }
                    break;
                }
                break;
            case 1:
                if (wg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                        String M0 = uo6.M0(2131747031, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{uo6.M0(2131747073, null), uo6.M0(2131747134, null)}, new j50(wg8Var, b3));
                        alertDialog$Builder.j(uo6.M0(2131752532, null), null);
                        wg8Var.showDialog(efVar);
                    }
                    break;
                }
                break;
            case 2:
                if (wg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g33 g33Var2 = new g33(null, false);
                        g33Var2.r = new pf8(wg8Var, b2);
                        wg8Var.presentFragment(g33Var2);
                    }
                    break;
                }
                break;
            default:
                if (wg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        g33 g33Var3 = new g33(null, false);
                        g33Var3.r = new pf8(wg8Var, b3);
                        wg8Var.presentFragment(g33Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
