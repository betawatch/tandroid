// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qb5 extends g09 {
    public final /* synthetic */ td5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb5(td5 td5Var, LaunchActivity launchActivity, mc5 mc5Var, bd5 bd5Var, pb5 pb5Var) {
        super(launchActivity, mc5Var, bd5Var, pb5Var);
        this.t1 = td5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
