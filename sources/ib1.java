// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ib1 extends nb1 {
    public final /* synthetic */ jb1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib1(jb1 jb1Var, int i) {
        super(i);
        this.l0 = jb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.l0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.l0.dismiss();
    }
}
