// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d48 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l58 b;

    public /* synthetic */ d48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                if (l58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var = new oz2(null, false);
                        oz2Var.r = new wp6(l58Var, view, (byte) 14);
                        l58Var.presentFragment(oz2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (l58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l58Var.getParentActivity());
                        String M0 = ue6.M0(2131747180, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{ue6.M0(2131747222, null), ue6.M0(2131747283, null)}, new b30(l58Var, b3));
                        alertDialog$Builder.j(ue6.M0(2131752562, null), null);
                        l58Var.showDialog(hdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (l58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var2 = new oz2(null, false);
                        oz2Var2.r = new e48(l58Var, b2);
                        l58Var.presentFragment(oz2Var2);
                    }
                    break;
                }
                break;
            default:
                if (l58Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        oz2 oz2Var3 = new oz2(null, false);
                        oz2Var3.r = new e48(l58Var, b3);
                        l58Var.presentFragment(oz2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
