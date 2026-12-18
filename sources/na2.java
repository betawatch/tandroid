// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ na2(Object obj, byte b) {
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
                ((ta2) obj).w0();
                break;
            case 1:
                ui7 ui7Var = (ui7) obj;
                if (!ui7Var.w0 && (view2 instanceof EditText)) {
                    cm.w1(ui7Var.V);
                    cm.g3(new fi7(ui7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((tw9) obj).J0();
                break;
            case 3:
                ky9 ky9Var = (ky9) obj;
                if (view2 != null && ky9Var.I(view2) != null) {
                    z = true;
                }
                ky9Var.m3 = z;
                if (view2 instanceof yv9) {
                    ky9Var.X3 = (yv9) view2;
                    break;
                }
                break;
            default:
                t1a t1aVar = (t1a) obj;
                t1aVar.z();
                v1a v1aVar = t1aVar.w;
                if (v1aVar != null) {
                    v1aVar.invalidate();
                    break;
                }
                break;
        }
    }
}
