// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o58 extends rj9 {
    public final /* synthetic */ dlb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o58(dlb dlbVar, Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, e68Var, bitmap, bitmap2, cn0Var);
        this.F = dlbVar;
    }

    @Override // rj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        dlb dlbVar = this.F;
        dlbVar.L0.b(indexOf);
        dlbVar.s(e21Var);
    }
}
