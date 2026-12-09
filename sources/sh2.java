// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sh2 extends e35 {
    public final /* synthetic */ ai2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh2(ai2 ai2Var, Activity activity, ai2 ai2Var2) {
        super(activity, ai2Var2);
        this.i1 = ai2Var;
    }

    @Override // e35
    public final void z0() {
        ai2 ai2Var = this.i1;
        ai2Var.getMessagesController().Q(ai2Var.getParentActivity(), ai2Var.n, ai2Var, new cf1(this, (byte) 27));
    }
}
