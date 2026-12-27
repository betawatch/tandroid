// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb2(Object obj, byte b) {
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
                ((hb2) obj).x0();
                break;
            case 1:
                hj7 hj7Var = (hj7) obj;
                if (!hj7Var.w0 && (view2 instanceof EditText)) {
                    an.x1(hj7Var.V);
                    an.i3(new ti7(hj7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((fx9) obj).J0();
                break;
            case 3:
                uy9 uy9Var = (uy9) obj;
                if (view2 != null && uy9Var.I(view2) != null) {
                    z = true;
                }
                uy9Var.l3 = z;
                if (view2 instanceof jw9) {
                    uy9Var.W3 = (jw9) view2;
                    break;
                }
                break;
            default:
                d2a d2aVar = (d2a) obj;
                d2aVar.z();
                f2a f2aVar = d2aVar.w;
                if (f2aVar != null) {
                    f2aVar.invalidate();
                    break;
                }
                break;
        }
    }
}
