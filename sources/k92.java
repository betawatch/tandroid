// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                cd7 cd7Var = (cd7) obj;
                if (!cd7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(cd7Var.S);
                    bm.g3(new oc7(cd7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((up9) obj).C0();
                break;
            case 3:
                kr9 kr9Var = (kr9) obj;
                if (view2 != null && kr9Var.H(view2) != null) {
                    z = true;
                }
                kr9Var.j3 = z;
                if (view2 instanceof zo9) {
                    kr9Var.U3 = (zo9) view2;
                    break;
                }
                break;
            default:
                tu9 tu9Var = (tu9) obj;
                tu9Var.z();
                vu9 vu9Var = tu9Var.w;
                if (vu9Var != null) {
                    vu9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
