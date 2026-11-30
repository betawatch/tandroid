// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class br0 extends fr0 {
    public final /* synthetic */ gr0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br0(gr0 gr0Var, Context context) {
        super(gr0Var, context);
        this.w = gr0Var;
    }

    @Override // fr0, r99
    public final void f() {
        super.f();
        gr0 gr0Var = this.w;
        if (gr0Var.r.getVisibility() == 0) {
            gr0Var.x.f();
        }
        o5b o5bVar = gr0Var.E;
        if (o5bVar != null) {
            f8b f8bVar = this.e;
            o5bVar.e(f8bVar != null && f8bVar.C, true);
        }
    }
}
