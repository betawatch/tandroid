// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi9 implements ohe, phe {
    public final /* synthetic */ li9 a;

    public /* synthetic */ gi9(li9 li9Var) {
        this.a = li9Var;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (lceVar.a == 16) {
            Object obj = lceVar.H;
            if (!(obj instanceof oi9) || !((oi9) obj).g) {
                this.a.q0(lceVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.o0((lce) obj, (View) obj2);
    }
}
