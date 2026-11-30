// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
