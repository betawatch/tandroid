// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz8 implements ve, cge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz8 b;

    public /* synthetic */ fz8(gz8 gz8Var, byte b) {
        this.a = b;
        this.b = gz8Var;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((zae) obj).d == 1) {
            cnd cndVar = (cnd) view;
            boolean z = !cndVar.e.h;
            gz8 gz8Var = this.b;
            gz8Var.n = z;
            cndVar.setChecked(z);
            gz8Var.d.j3.O(true);
            gz8Var.h0(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        gz8 gz8Var = this.b;
        switch (b) {
            case 0:
                gz8Var.l0();
                break;
            default:
                gz8Var.finishFragment();
                break;
        }
    }
}
