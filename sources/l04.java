// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l04 extends jp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ t04 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l04(t04 t04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = t04Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        t04 t04Var = this.f0;
        switch (b) {
            case 0:
                t04Var.invalidate();
                break;
            default:
                t04Var.invalidate();
                break;
        }
    }
}
