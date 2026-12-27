// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class if8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ if8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                if (rg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        z23 z23Var = new z23(null, false);
                        z23Var.r = new rt6(rg8Var, view, (byte) 19);
                        rg8Var.presentFragment(z23Var);
                    }
                    break;
                }
                break;
            case 1:
                if (rg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg8Var.getParentActivity());
                        String M0 = oo6.M0(2131747031, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{oo6.M0(2131747073, null), oo6.M0(2131747134, null)}, new h50(rg8Var, b3));
                        alertDialog$Builder.j(oo6.M0(2131752532, null), null);
                        rg8Var.showDialog(dfVar);
                    }
                    break;
                }
                break;
            case 2:
                if (rg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        z23 z23Var2 = new z23(null, false);
                        z23Var2.r = new kf8(rg8Var, b2);
                        rg8Var.presentFragment(z23Var2);
                    }
                    break;
                }
                break;
            default:
                if (rg8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        z23 z23Var3 = new z23(null, false);
                        z23Var3.r = new kf8(rg8Var, b3);
                        rg8Var.presentFragment(z23Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
