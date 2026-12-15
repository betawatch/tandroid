// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tqa extends pw1 {
    public final /* synthetic */ nsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqa(nsa nsaVar, Context context, dr5 dr5Var, Bundle bundle) {
        super(context, dr5Var, bundle);
        this.f = nsaVar;
    }

    @Override // pw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
