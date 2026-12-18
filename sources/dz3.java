// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dz3 extends jo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ lz3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz3(lz3 lz3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = lz3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        lz3 lz3Var = this.f0;
        switch (b) {
            case 0:
                lz3Var.invalidate();
                break;
            default:
                lz3Var.invalidate();
                break;
        }
    }
}
