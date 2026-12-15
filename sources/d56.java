// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d56 extends pj9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ zk8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d56(zk8 zk8Var, Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, c68Var, bitmap, null, null);
        this.G = zk8Var;
        this.F = bitmap2;
    }

    @Override // pj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        zk8 zk8Var = this.G;
        zk8Var.U0.b(indexOf);
        zk8Var.s(e21Var);
    }
}
