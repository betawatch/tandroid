// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fvb extends bv5 {
    public final /* synthetic */ nvb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fvb(nvb nvbVar, Context context) {
        super(context);
        this.a = nvbVar;
    }

    @Override // bv5, android.view.View
    public final void invalidate() {
        super.invalidate();
        u50 u50Var = this.a.J0;
        if (u50Var != null) {
            u50Var.m();
        }
    }
}
