// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cc8 extends nq9 {
    public final /* synthetic */ vsb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc8(vsb vsbVar, Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, sc8Var, bitmap, bitmap2, tn0Var);
        this.I = vsbVar;
    }

    @Override // nq9
    public final void g(v21 v21Var) {
        int indexOf = v21.a.indexOf(v21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        vsb vsbVar = this.I;
        vsbVar.O0.b(indexOf);
        vsbVar.s(v21Var);
    }
}
