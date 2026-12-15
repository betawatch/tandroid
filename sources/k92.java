// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                bd7 bd7Var = (bd7) obj;
                if (!bd7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(bd7Var.S);
                    bm.g3(new nc7(bd7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((tp9) obj).C0();
                break;
            case 3:
                jr9 jr9Var = (jr9) obj;
                if (view2 != null && jr9Var.H(view2) != null) {
                    z = true;
                }
                jr9Var.j3 = z;
                if (view2 instanceof yo9) {
                    jr9Var.U3 = (yo9) view2;
                    break;
                }
                break;
            default:
                su9 su9Var = (su9) obj;
                su9Var.z();
                uu9 uu9Var = su9Var.w;
                if (uu9Var != null) {
                    uu9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
