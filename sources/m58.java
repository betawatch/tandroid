// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m58 extends pj9 {
    public final /* synthetic */ blb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m58(blb blbVar, Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, c68Var, bitmap, bitmap2, cn0Var);
        this.F = blbVar;
    }

    @Override // pj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        blb blbVar = this.F;
        blbVar.L0.b(indexOf);
        blbVar.s(e21Var);
    }
}
