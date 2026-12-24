// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kd1 extends pd1 {
    public final /* synthetic */ ld1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd1(ld1 ld1Var, int i) {
        super(i);
        this.l0 = ld1Var;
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
