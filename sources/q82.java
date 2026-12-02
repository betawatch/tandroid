// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q82 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q82(Object obj, byte b) {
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
                ((w82) obj).w0();
                break;
            case 1:
                z97 z97Var = (z97) obj;
                if (!z97Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(z97Var.S);
                    gl.e3(new l97(z97Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((rl9) obj).B0();
                break;
            case 3:
                in9 in9Var = (in9) obj;
                if (view2 != null && in9Var.G(view2) != null) {
                    z = true;
                }
                in9Var.i3 = z;
                if (view2 instanceof xk9) {
                    in9Var.T3 = (xk9) view2;
                    break;
                }
                break;
            default:
                rq9 rq9Var = (rq9) obj;
                rq9Var.z();
                tq9 tq9Var = rq9Var.w;
                if (tq9Var != null) {
                    tq9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
