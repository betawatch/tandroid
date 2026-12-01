// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mma extends wv1 {
    public final /* synthetic */ eoa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(eoa eoaVar, Context context, xn5 xn5Var, Bundle bundle) {
        super(context, xn5Var, bundle);
        this.f = eoaVar;
    }

    @Override // wv1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
