// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dab extends wde {
    public final /* synthetic */ iab T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dab(iab iabVar, oo9 oo9Var, Context context, int i, hz8 hz8Var, krd krdVar) {
        super(oo9Var, context, i, 0, true, hz8Var, krdVar);
        this.T = iabVar;
    }

    @Override // wde, to9
    public final void t(pp9 pp9Var, int i) {
        super.t(pp9Var, i);
        View view = pp9Var.a;
        if (view instanceof gab) {
            gab gabVar = (gab) view;
            eab eabVar = gabVar.w;
            boolean W0 = this.T.W0(eabVar);
            gabVar.c.f(W0, false);
            gabVar.r.a(W0, false);
            gabVar.setOnClickListener(new n69(this, eabVar, (byte) 19));
        }
    }
}
