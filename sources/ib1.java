// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ib1 extends nb1 {
    public final /* synthetic */ jb1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib1(jb1 jb1Var, int i) {
        super(i);
        this.i0 = jb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.i0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.i0.dismiss();
    }
}
