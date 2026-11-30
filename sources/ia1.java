// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ia1 extends na1 {
    public final /* synthetic */ ja1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia1(ja1 ja1Var, int i) {
        super(i);
        this.i0 = ja1Var;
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
