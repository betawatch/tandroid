// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sv3 extends un {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ aw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv3(aw3 aw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = aw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        aw3 aw3Var = this.f0;
        switch (b) {
            case 0:
                aw3Var.invalidate();
                break;
            default:
                aw3Var.invalidate();
                break;
        }
    }
}
