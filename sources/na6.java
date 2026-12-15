// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class na6 extends ft8 {
    public final /* synthetic */ za6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na6(za6 za6Var, Context context, rxb rxbVar) {
        super(rxbVar, context, true);
        this.S = za6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
