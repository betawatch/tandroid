// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p78 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w88 b;

    public /* synthetic */ p78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                if (w88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        r03 r03Var = new r03(null, false);
                        r03Var.r = new ns6(w88Var, view, (byte) 14);
                        w88Var.presentFragment(r03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (w88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
                        String M0 = kh6.M0(2131747132, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{kh6.M0(2131747174, null), kh6.M0(2131747235, null)}, new z30(w88Var, b3));
                        alertDialog$Builder.j(kh6.M0(2131752563, null), null);
                        w88Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (w88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        r03 r03Var2 = new r03(null, false);
                        r03Var2.r = new q78(w88Var, b2);
                        w88Var.presentFragment(r03Var2);
                    }
                    break;
                }
                break;
            default:
                if (w88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        r03 r03Var3 = new r03(null, false);
                        r03Var3.r = new q78(w88Var, b3);
                        w88Var.presentFragment(r03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
