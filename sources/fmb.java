// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fmb extends dp5 {
    public final /* synthetic */ nmb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmb(nmb nmbVar, Context context) {
        super(context);
        this.a = nmbVar;
    }

    @Override // dp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
