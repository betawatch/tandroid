// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tt1 extends pq0 {
    public final /* synthetic */ xt1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(xt1 xt1Var, Context context, int i, ysb ysbVar) {
        super(i, ysbVar, context);
        this.M = xt1Var;
    }

    @Override // pq0
    public final int getSideMenuWidth() {
        ov1 ov1Var = this.M.R;
        int i = ov1.Ed;
        return ov1Var.m7();
    }
}
