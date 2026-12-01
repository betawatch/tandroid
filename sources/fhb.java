// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class fhb extends vl5 {
    public final /* synthetic */ nhb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhb(nhb nhbVar, Context context) {
        super(context);
        this.a = nhbVar;
    }

    @Override // vl5, android.view.View
    public final void invalidate() {
        super.invalidate();
        m30 m30Var = this.a.G0;
        if (m30Var != null) {
            m30Var.m();
        }
    }
}
