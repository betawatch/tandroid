// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f04 extends hp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ o04 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f04(o04 o04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = o04Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        o04 o04Var = this.f0;
        switch (b) {
            case 0:
                o04Var.invalidate();
                break;
            default:
                o04Var.invalidate();
                break;
        }
    }
}
