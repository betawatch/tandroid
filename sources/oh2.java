// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oh2 extends z15 {
    public final /* synthetic */ wh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh2(wh2 wh2Var, Activity activity, wh2 wh2Var2) {
        super(activity, wh2Var2);
        this.i1 = wh2Var;
    }

    @Override // z15
    public final void z0() {
        wh2 wh2Var = this.i1;
        wh2Var.getMessagesController().Q(wh2Var.getParentActivity(), wh2Var.n, wh2Var, new gf1(this, (byte) 26));
    }
}
