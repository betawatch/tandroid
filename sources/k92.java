// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ed7 ed7Var = (ed7) obj;
                if (!ed7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(ed7Var.S);
                    bm.g3(new qc7(ed7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((wp9) obj).C0();
                break;
            case 3:
                mr9 mr9Var = (mr9) obj;
                if (view2 != null && mr9Var.H(view2) != null) {
                    z = true;
                }
                mr9Var.j3 = z;
                if (view2 instanceof bp9) {
                    mr9Var.U3 = (bp9) view2;
                    break;
                }
                break;
            default:
                wu9 wu9Var = (wu9) obj;
                wu9Var.z();
                yu9 yu9Var = wu9Var.w;
                if (yu9Var != null) {
                    yu9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
