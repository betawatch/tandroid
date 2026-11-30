// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aka extends kv1 {
    public final /* synthetic */ sla f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aka(sla slaVar, Context context, vl5 vl5Var, Bundle bundle) {
        super(context, vl5Var, bundle);
        this.f = slaVar;
    }

    @Override // kv1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
