// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh2 implements fe, pfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ oh2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((ebc) obj, (View) obj2);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.f0();
                break;
            case 1:
                sh2Var.finishFragment();
                break;
            default:
                sh2Var.f0();
                break;
        }
    }
}
