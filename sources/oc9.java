// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oc9 extends ro4 {
    public final /* synthetic */ tc9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc9(tc9 tc9Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.V = tc9Var;
    }

    @Override // ro4
    public final int getAdditionalHeight() {
        y97 y97Var;
        tc9 tc9Var = this.V;
        if (tc9Var.I.isEmpty() || (y97Var = tc9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + y97Var.getMeasuredHeight();
    }
}
