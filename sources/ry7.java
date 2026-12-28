// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ry7 extends y6a {
    public final /* synthetic */ wy7 d;

    public ry7(wy7 wy7Var) {
        this.d = wy7Var;
    }

    @Override // y6a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // y6a
    public final CharSequence d() {
        wy7 wy7Var = this.d;
        e8f e8fVar = wy7Var.y0;
        int i = wy7Var.L;
        return e8fVar != null ? (CharSequence) e8fVar.a(Integer.valueOf(i)) : wy7Var.d(i);
    }
}
