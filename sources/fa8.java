// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb8 b;

    public /* synthetic */ fa8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                if (mb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var = new h03(null, false);
                        h03Var.r = new ao6(mb8Var, view, (byte) 20);
                        mb8Var.presentFragment(h03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (mb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                        String M0 = fj6.M0(2131746998, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131747040, null), fj6.M0(2131747101, null)}, new s40(mb8Var, b3));
                        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
                        mb8Var.showDialog(zeVar);
                    }
                    break;
                }
                break;
            case 2:
                if (mb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var2 = new h03(null, false);
                        h03Var2.r = new ha8(mb8Var, b2);
                        mb8Var.presentFragment(h03Var2);
                    }
                    break;
                }
                break;
            default:
                if (mb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var3 = new h03(null, false);
                        h03Var3.r = new ha8(mb8Var, b3);
                        mb8Var.presentFragment(h03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
