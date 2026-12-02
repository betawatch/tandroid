// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
