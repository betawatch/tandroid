// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dg2 extends tz4 {
    public final /* synthetic */ lg2 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg2(lg2 lg2Var, Activity activity, lg2 lg2Var2) {
        super(activity, lg2Var2);
        this.m1 = lg2Var;
    }

    @Override // tz4
    public final void F0() {
        lg2 lg2Var = this.m1;
        lg2Var.getMessagesController().Q(lg2Var.getParentActivity(), lg2Var.n, lg2Var, new ce1(this, (byte) 26));
    }
}
