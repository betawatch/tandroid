// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c48 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j58 b;

    public /* synthetic */ c48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                if (j58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var = new oz2(null, false);
                        oz2Var.r = new xp6(j58Var, view, (byte) 14);
                        j58Var.presentFragment(oz2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (j58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                        String M0 = ve6.M0(2131747185, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{ve6.M0(2131747227, null), ve6.M0(2131747288, null)}, new b30(j58Var, b3));
                        alertDialog$Builder.j(ve6.M0(2131752562, null), null);
                        j58Var.showDialog(hdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (j58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var2 = new oz2(null, false);
                        oz2Var2.r = new d48(j58Var, b2);
                        j58Var.presentFragment(oz2Var2);
                    }
                    break;
                }
                break;
            default:
                if (j58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var3 = new oz2(null, false);
                        oz2Var3.r = new d48(j58Var, b3);
                        j58Var.presentFragment(oz2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
