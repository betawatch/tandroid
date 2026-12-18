// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sd1 extends jo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ td1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd1(td1 td1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = td1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        td1 td1Var = this.f0;
        switch (b) {
            case 0:
                td1Var.invalidateSelf();
                break;
            default:
                td1Var.invalidateSelf();
                break;
        }
    }
}
