// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ db2(Object obj, byte b) {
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
                ((ib2) obj).x0();
                break;
            case 1:
                vj7 vj7Var = (vj7) obj;
                if (!vj7Var.w0 && (view2 instanceof EditText)) {
                    an.x1(vj7Var.V);
                    an.i3(new hj7(vj7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((ey9) obj).J0();
                break;
            case 3:
                uz9 uz9Var = (uz9) obj;
                if (view2 != null && uz9Var.I(view2) != null) {
                    z = true;
                }
                uz9Var.l3 = z;
                if (view2 instanceof ix9) {
                    uz9Var.W3 = (ix9) view2;
                    break;
                }
                break;
            default:
                c3a c3aVar = (c3a) obj;
                c3aVar.z();
                e3a e3aVar = c3aVar.w;
                if (e3aVar != null) {
                    e3aVar.invalidate();
                    break;
                }
                break;
        }
    }
}
