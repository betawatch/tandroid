// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u11 extends rl4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ u11(byte b) {
        this.a = b;
    }

    @Override // rl4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a21) obj).inOutOffset;
            case 1:
                return ((mk6) obj).O;
            default:
                return ((mk6) obj).N;
        }
    }

    @Override // rl4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((a21) obj).setInOutOffset(f);
                break;
            case 1:
                mk6 mk6Var = (mk6) obj;
                mk6Var.O = f;
                mk6Var.invalidate();
                break;
            default:
                mk6 mk6Var2 = (mk6) obj;
                mk6Var2.N = f;
                mk6Var2.invalidate();
                break;
        }
    }
}
