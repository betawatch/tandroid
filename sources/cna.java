// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
