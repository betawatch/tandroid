// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ja6 extends nq9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ sr8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja6(sr8 sr8Var, Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, sc8Var, bitmap, null, null);
        this.J = sr8Var;
        this.I = bitmap2;
    }

    @Override // nq9
    public final void g(v21 v21Var) {
        int indexOf = v21.a.indexOf(v21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        sr8 sr8Var = this.J;
        sr8Var.X0.b(indexOf);
        sr8Var.s(v21Var);
    }
}
