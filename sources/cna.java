// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cna extends kw1 {
    public final /* synthetic */ uoa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cna(uoa uoaVar, Context context, so5 so5Var, Bundle bundle) {
        super(context, so5Var, bundle);
        this.f = uoaVar;
    }

    @Override // kw1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
