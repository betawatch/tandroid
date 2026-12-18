// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lc1 extends qc1 {
    public final /* synthetic */ mc1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(mc1 mc1Var, int i) {
        super(i);
        this.l0 = mc1Var;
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
