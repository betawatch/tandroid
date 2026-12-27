// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk2 implements ve, cge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk2 b;

    public /* synthetic */ pk2(tk2 tk2Var, byte b) {
        this.a = b;
        this.b = tk2Var;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.m0((zae) obj, (View) obj2);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        tk2 tk2Var = this.b;
        switch (b) {
            case 0:
                tk2Var.n0();
                break;
            case 1:
                tk2Var.finishFragment();
                break;
            default:
                tk2Var.n0();
                break;
        }
    }
}
