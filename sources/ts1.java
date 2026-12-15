// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ts1 extends ag2 {
    public final /* synthetic */ gw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(gw1 gw1Var, Context context) {
        super(context);
        this.f = gw1Var;
    }

    @Override // ag2
    public final void a(boolean z) {
        gw1 gw1Var = this.f;
        gw1Var.E5();
        gw1Var.C5();
        gw1Var.F5();
        gw1Var.G5();
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            gw1Var.K7();
        } else {
            gw1Var.fa = true;
            gw1Var.Qc();
        }
    }
}
