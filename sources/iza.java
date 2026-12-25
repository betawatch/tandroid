// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iza extends fy1 {
    public final /* synthetic */ a1b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iza(a1b a1bVar, Context context, dx5 dx5Var, Bundle bundle) {
        super(context, dx5Var, bundle);
        this.f = a1bVar;
    }

    @Override // fy1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
