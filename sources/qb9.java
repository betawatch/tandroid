// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qb9 extends bo4 {
    public final /* synthetic */ vb9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb9(vb9 vb9Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.V = vb9Var;
    }

    @Override // bo4
    public final int getAdditionalHeight() {
        j97 j97Var;
        vb9 vb9Var = this.V;
        if (vb9Var.I.isEmpty() || (j97Var = vb9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + j97Var.getMeasuredHeight();
    }
}
