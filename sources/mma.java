// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mma extends wv1 {
    public final /* synthetic */ foa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(foa foaVar, Context context, wn5 wn5Var, Bundle bundle) {
        super(context, wn5Var, bundle);
        this.f = foaVar;
    }

    @Override // wv1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
