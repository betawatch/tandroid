// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl8 implements fe, pfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul8 b;

    public /* synthetic */ sl8(ul8 ul8Var, byte b) {
        this.a = b;
        this.b = ul8Var;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((ebc) obj).d == 1) {
            xnb xnbVar = (xnb) view;
            boolean z = !xnbVar.e.h;
            ul8 ul8Var = this.b;
            ul8Var.n = z;
            xnbVar.setChecked(z);
            ul8Var.d.g3.O(true);
            ul8Var.Z(true);
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        ul8 ul8Var = this.b;
        switch (b) {
            case 0:
                ul8Var.d0();
                break;
            default:
                ul8Var.finishFragment();
                break;
        }
    }
}
