// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ej2 extends x75 {
    public final /* synthetic */ mj2 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej2(mj2 mj2Var, Activity activity, mj2 mj2Var2) {
        super(activity, mj2Var2);
        this.l1 = mj2Var;
    }

    @Override // x75
    public final void y0() {
        mj2 mj2Var = this.l1;
        mj2Var.getMessagesController().Q(mj2Var.getParentActivity(), mj2Var.n, mj2Var, new wf1(this, (byte) 25));
    }
}
