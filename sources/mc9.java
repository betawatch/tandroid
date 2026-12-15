// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mc9 extends ro4 {
    public final /* synthetic */ rc9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc9(rc9 rc9Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.V = rc9Var;
    }

    @Override // ro4
    public final int getAdditionalHeight() {
        w97 w97Var;
        rc9 rc9Var = this.V;
        if (rc9Var.I.isEmpty() || (w97Var = rc9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + w97Var.getMeasuredHeight();
    }
}
