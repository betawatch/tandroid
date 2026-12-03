// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class n26 extends zf9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ kh8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n26(kh8 kh8Var, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, m28Var, bitmap, null, null);
        this.G = kh8Var;
        this.F = bitmap2;
    }

    @Override // zf9
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        kh8 kh8Var = this.G;
        kh8Var.n1.b(indexOf);
        kh8Var.s(u11Var);
    }
}
