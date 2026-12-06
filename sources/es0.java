// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class es0 extends is0 {
    public final /* synthetic */ js0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(js0 js0Var, Context context) {
        super(js0Var, context);
        this.w = js0Var;
    }

    @Override // is0, ie9
    public final void f() {
        super.f();
        js0 js0Var = this.w;
        if (js0Var.r.getVisibility() == 0) {
            js0Var.x.f();
        }
        pab pabVar = js0Var.E;
        if (pabVar != null) {
            idb idbVar = this.e;
            pabVar.e(idbVar != null && idbVar.C, true);
        }
    }
}
