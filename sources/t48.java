// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t48 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ t48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i03 i03Var = new i03(null, false);
                        i03Var.r = new rq6(b68Var, view, (byte) 14);
                        b68Var.presentFragment(i03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                        String M0 = qf6.M0(2131747180, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{qf6.M0(2131747222, null), qf6.M0(2131747283, null)}, new p30(b68Var, b3));
                        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
                        b68Var.showDialog(qdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i03 i03Var2 = new i03(null, false);
                        i03Var2.r = new u48(b68Var, b2);
                        b68Var.presentFragment(i03Var2);
                    }
                    break;
                }
                break;
            default:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i03 i03Var3 = new i03(null, false);
                        i03Var3.r = new u48(b68Var, b3);
                        b68Var.presentFragment(i03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
