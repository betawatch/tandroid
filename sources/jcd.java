// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jcd extends z85 {
    public final /* synthetic */ sk2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcd(sk2 sk2Var, sk2 sk2Var2) {
        super(sk2Var, 1.0f);
        this.H = sk2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
