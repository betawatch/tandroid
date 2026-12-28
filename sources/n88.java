// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n88 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ n88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        f03 f03Var = new f03(null, false);
                        f03Var.r = new ln6(u98Var, view, (byte) 19);
                        u98Var.presentFragment(f03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                        String M0 = ki6.M0(2131747031, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131747073, null), ki6.M0(2131747134, null)}, new s40(u98Var, b3));
                        alertDialog$Builder.j(ki6.M0(2131752532, null), null);
                        u98Var.showDialog(zeVar);
                    }
                    break;
                }
                break;
            case 2:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        f03 f03Var2 = new f03(null, false);
                        f03Var2.r = new p88(u98Var, b2);
                        u98Var.presentFragment(f03Var2);
                    }
                    break;
                }
                break;
            default:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        f03 f03Var3 = new f03(null, false);
                        f03Var3.r = new p88(u98Var, b3);
                        u98Var.presentFragment(f03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
