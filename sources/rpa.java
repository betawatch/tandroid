// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rpa extends sw1 {
    public final /* synthetic */ kra f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpa(kra kraVar, Context context, jq5 jq5Var, Bundle bundle) {
        super(context, jq5Var, bundle);
        this.f = kraVar;
    }

    @Override // sw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
