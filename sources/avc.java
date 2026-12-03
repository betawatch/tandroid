// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class avc extends f15 {
    public final /* synthetic */ fm1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avc(fm1 fm1Var, fm1 fm1Var2) {
        super(fm1Var, 1.0f);
        this.E = fm1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
