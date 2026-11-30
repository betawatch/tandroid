// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u72(Object obj, byte b) {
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
                ((b82) obj).d0();
                break;
            case 1:
                x77 x77Var = (x77) obj;
                if (!x77Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(x77Var.S);
                    gl.e3(new j77(x77Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((gj9) obj).A0();
                break;
            case 3:
                xk9 xk9Var = (xk9) obj;
                if (view2 != null && xk9Var.G(view2) != null) {
                    z = true;
                }
                xk9Var.i3 = z;
                if (view2 instanceof mi9) {
                    xk9Var.T3 = (mi9) view2;
                    break;
                }
                break;
            default:
                fo9 fo9Var = (fo9) obj;
                fo9Var.z();
                ho9 ho9Var = fo9Var.w;
                if (ho9Var != null) {
                    ho9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
