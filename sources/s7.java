// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class s7 extends un {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ w7 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s7(w7 w7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = w7Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        w7 w7Var = this.f0;
        switch (b) {
            case 0:
                w7Var.invalidate();
                break;
            default:
                w7Var.invalidate();
                break;
        }
    }
}
