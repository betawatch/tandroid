// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bi2 extends e45 {
    public final /* synthetic */ ji2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi2(ji2 ji2Var, Activity activity, ji2 ji2Var2) {
        super(activity, ji2Var2);
        this.i1 = ji2Var;
    }

    @Override // e45
    public final void A0() {
        ji2 ji2Var = this.i1;
        ji2Var.getMessagesController().Q(ji2Var.getParentActivity(), ji2Var.n, ji2Var, new bf1(this, (byte) 27));
    }
}
