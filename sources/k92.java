// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q92) obj).x0();
                break;
            case 1:
                yc7 yc7Var = (yc7) obj;
                if (!yc7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(yc7Var.S);
                    bm.g3(new jc7(yc7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((pp9) obj).C0();
                break;
            case 3:
                gr9 gr9Var = (gr9) obj;
                if (view2 != null && gr9Var.H(view2) != null) {
                    z = true;
                }
                gr9Var.j3 = z;
                if (view2 instanceof vo9) {
                    gr9Var.U3 = (vo9) view2;
                    break;
                }
                break;
            default:
                pu9 pu9Var = (pu9) obj;
                pu9Var.z();
                ru9 ru9Var = pu9Var.w;
                if (ru9Var != null) {
                    ru9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
