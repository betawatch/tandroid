// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class le1 extends hp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ me1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le1(me1 me1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = me1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        me1 me1Var = this.f0;
        switch (b) {
            case 0:
                me1Var.invalidateSelf();
                break;
            default:
                me1Var.invalidateSelf();
                break;
        }
    }
}
