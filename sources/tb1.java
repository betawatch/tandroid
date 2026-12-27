// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements ohe, phe, s78 {
    public final /* synthetic */ gc1 a;

    public /* synthetic */ tb1(gc1 gc1Var) {
        this.a = gc1Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        return this.a.onInsetsInternal(view, w9fVar);
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = lceVar.H;
        if (obj instanceof dc1) {
            this.a.i0(((dc1) obj).c, (cc1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.r0((lce) obj, (View) obj2);
    }
}
