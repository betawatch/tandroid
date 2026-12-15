// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l58 extends oj9 {
    public final /* synthetic */ ykb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l58(ykb ykbVar, Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, b68Var, bitmap, bitmap2, cn0Var);
        this.F = ykbVar;
    }

    @Override // oj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ykb ykbVar = this.F;
        ykbVar.L0.b(indexOf);
        ykbVar.s(e21Var);
    }
}
