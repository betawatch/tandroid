// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ks0 extends os0 {
    public final /* synthetic */ ps0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override // os0, lg9
    public final void f() {
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        zcb zcbVar = ps0Var.E;
        if (zcbVar != null) {
            rfb rfbVar = this.e;
            zcbVar.e(rfbVar != null && rfbVar.C, true);
        }
    }
}
