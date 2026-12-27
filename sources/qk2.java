// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk2 implements ve, ohe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk2 b;

    public /* synthetic */ qk2(uk2 uk2Var, byte b) {
        this.a = b;
        this.b = uk2Var;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.m0((lce) obj, (View) obj2);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        uk2 uk2Var = this.b;
        switch (b) {
            case 0:
                uk2Var.n0();
                break;
            case 1:
                uk2Var.finishFragment();
                break;
            default:
                uk2Var.n0();
                break;
        }
    }
}
