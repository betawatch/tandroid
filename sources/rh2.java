// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rh2 extends e35 {
    public final /* synthetic */ zh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh2(zh2 zh2Var, Activity activity, zh2 zh2Var2) {
        super(activity, zh2Var2);
        this.i1 = zh2Var;
    }

    @Override // e35
    public final void z0() {
        zh2 zh2Var = this.i1;
        zh2Var.getMessagesController().Q(zh2Var.getParentActivity(), zh2Var.n, zh2Var, new bf1(this, (byte) 27));
    }
}
