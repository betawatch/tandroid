// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
