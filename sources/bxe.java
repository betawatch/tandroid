// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bxe extends kxe {
    public final /* synthetic */ wu1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxe(Object obj, wu1 wu1Var, boolean z) {
        super(obj, null, true);
        this.p2 = wu1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        uu1 uu1Var = this.p2.Na;
        uu1Var.s(uu1Var.f, uu1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
