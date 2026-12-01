// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e42 extends c86 {
    public final /* synthetic */ l32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e42(l32 l32Var, Context context) {
        super(context);
        this.r = l32Var;
    }

    @Override // c86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        p42 p42Var = (p42) this.r.V;
        return mm9.f(56.0f, p42Var.K.getPaddingTop() - p42Var.d.T.c, k);
    }

    @Override // c86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
