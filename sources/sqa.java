// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sqa extends hsa {
    public final /* synthetic */ nsa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqa(nsa nsaVar, Context context) {
        super(nsaVar, context);
        this.h = nsaVar;
    }

    @Override // fg9
    public final void f() {
        super.f();
        nsa nsaVar = this.h;
        gra R = nsaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        nsaVar.L.f();
    }
}
