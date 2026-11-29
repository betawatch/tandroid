// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r82 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r82(Object obj, byte b) {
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
                ((y82) obj).e0();
                break;
            case 1:
                r87 r87Var = (r87) obj;
                if (!r87Var.t0 && (view2 instanceof EditText)) {
                    hm.t1(r87Var.S);
                    hm.d3(new d87(r87Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((qj9) obj).B0();
                break;
            case 3:
                hl9 hl9Var = (hl9) obj;
                if (view2 != null && hl9Var.G(view2) != null) {
                    z = true;
                }
                hl9Var.i3 = z;
                if (view2 instanceof vi9) {
                    hl9Var.T3 = (vi9) view2;
                    break;
                }
                break;
            default:
                po9 po9Var = (po9) obj;
                po9Var.z();
                ro9 ro9Var = po9Var.w;
                if (ro9Var != null) {
                    ro9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
