// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d92(Object obj, byte b) {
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
                ((j92) obj).w0();
                break;
            case 1:
                sa7 sa7Var = (sa7) obj;
                if (!sa7Var.t0 && (view2 instanceof EditText)) {
                    ol.u1(sa7Var.S);
                    ol.e3(new ea7(sa7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((gm9) obj).B0();
                break;
            case 3:
                xn9 xn9Var = (xn9) obj;
                if (view2 != null && xn9Var.G(view2) != null) {
                    z = true;
                }
                xn9Var.i3 = z;
                if (view2 instanceof ml9) {
                    xn9Var.T3 = (ml9) view2;
                    break;
                }
                break;
            default:
                gr9 gr9Var = (gr9) obj;
                gr9Var.z();
                ir9 ir9Var = gr9Var.w;
                if (ir9Var != null) {
                    ir9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
