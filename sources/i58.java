// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i58 extends lj9 {
    public final /* synthetic */ rkb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(rkb rkbVar, Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, y58Var, bitmap, bitmap2, cn0Var);
        this.F = rkbVar;
    }

    @Override // lj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        rkb rkbVar = this.F;
        rkbVar.L0.b(indexOf);
        rkbVar.s(e21Var);
    }
}
