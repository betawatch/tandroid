// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dh6 extends r09 {
    public final /* synthetic */ ph6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh6(ph6 ph6Var, Context context, z6c z6cVar) {
        super(z6cVar, context, true);
        this.a0 = ph6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
