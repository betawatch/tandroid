// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e92(Object obj, byte b) {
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
                ((k92) obj).w0();
                break;
            case 1:
                ua7 ua7Var = (ua7) obj;
                if (!ua7Var.t0 && (view2 instanceof EditText)) {
                    pl.v1(ua7Var.S);
                    pl.f3(new ga7(ua7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((hm9) obj).B0();
                break;
            case 3:
                xn9 xn9Var = (xn9) obj;
                if (view2 != null && xn9Var.G(view2) != null) {
                    z = true;
                }
                xn9Var.i3 = z;
                if (view2 instanceof nl9) {
                    xn9Var.T3 = (nl9) view2;
                    break;
                }
                break;
            default:
                hr9 hr9Var = (hr9) obj;
                hr9Var.z();
                jr9 jr9Var = hr9Var.w;
                if (jr9Var != null) {
                    jr9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
