// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dd1 extends id1 {
    public final /* synthetic */ ed1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd1(ed1 ed1Var, int i) {
        super(i);
        this.l0 = ed1Var;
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
