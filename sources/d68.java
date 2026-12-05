// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d68 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k78 b;

    public /* synthetic */ d68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                if (k78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var = new h03(null, false);
                        h03Var.r = new cr6(k78Var, view, (byte) 14);
                        k78Var.presentFragment(h03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (k78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(k78Var.getParentActivity());
                        String M0 = ag6.M0(2131747140, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{ag6.M0(2131747182, null), ag6.M0(2131747243, null)}, new p30(k78Var, b3));
                        alertDialog$Builder.j(ag6.M0(2131752562, null), null);
                        k78Var.showDialog(qdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (k78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var2 = new h03(null, false);
                        h03Var2.r = new e68(k78Var, b2);
                        k78Var.presentFragment(h03Var2);
                    }
                    break;
                }
                break;
            default:
                if (k78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var3 = new h03(null, false);
                        h03Var3.r = new e68(k78Var, b3);
                        k78Var.presentFragment(h03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
