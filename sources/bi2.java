// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bi2 extends v35 {
    public final /* synthetic */ ji2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi2(ji2 ji2Var, Activity activity, ji2 ji2Var2) {
        super(activity, ji2Var2);
        this.i1 = ji2Var;
    }

    @Override // v35
    public final void z0() {
        ji2 ji2Var = this.i1;
        ji2Var.getMessagesController().Q(ji2Var.getParentActivity(), ji2Var.n, ji2Var, new ff1(this, (byte) 26));
    }
}
