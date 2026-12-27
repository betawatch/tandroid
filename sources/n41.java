// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n41 extends jt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n41(byte b) {
        this.a = b;
    }

    @Override // jt4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((t41) obj).inOutOffset;
            case 1:
                return ((lw6) obj).R;
            default:
                return ((lw6) obj).Q;
        }
    }

    @Override // jt4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((t41) obj).setInOutOffset(f);
                break;
            case 1:
                lw6 lw6Var = (lw6) obj;
                lw6Var.R = f;
                lw6Var.invalidate();
                break;
            default:
                lw6 lw6Var2 = (lw6) obj;
                lw6Var2.Q = f;
                lw6Var2.invalidate();
                break;
        }
    }
}
