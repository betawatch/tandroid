// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sb6 extends fs9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ ft8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb6(ft8 ft8Var, Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, he8Var, bitmap, null, null);
        this.J = ft8Var;
        this.I = bitmap2;
    }

    @Override // fs9
    public final void g(v31 v31Var) {
        int indexOf = v31.a.indexOf(v31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        ft8 ft8Var = this.J;
        ft8Var.X0.b(indexOf);
        ft8Var.s(v31Var);
    }
}
