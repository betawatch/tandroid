// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a89 extends sm4 {
    public final /* synthetic */ f89 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a89(f89 f89Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.V = f89Var;
    }

    @Override // sm4
    public final int getAdditionalHeight() {
        v67 v67Var;
        f89 f89Var = this.V;
        if (f89Var.I.isEmpty() || (v67Var = f89Var.K) == null) {
            return 0;
        }
        return gl.M(8.0f) + v67Var.getMeasuredHeight();
    }
}
