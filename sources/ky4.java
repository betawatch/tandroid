// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky4 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny4 b;

    public /* synthetic */ ky4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.b(f / 1000.0f);
                break;
            default:
                ny4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
