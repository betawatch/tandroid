// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a56 extends lj9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ vk8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a56(vk8 vk8Var, Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, y58Var, bitmap, null, null);
        this.G = vk8Var;
        this.F = bitmap2;
    }

    @Override // lj9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        vk8 vk8Var = this.G;
        vk8Var.U0.b(indexOf);
        vk8Var.s(e21Var);
    }
}
