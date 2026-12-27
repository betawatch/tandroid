// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o41 extends kt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o41(byte b) {
        this.a = b;
    }

    @Override // kt4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((u41) obj).inOutOffset;
            case 1:
                return ((nw6) obj).R;
            default:
                return ((nw6) obj).Q;
        }
    }

    @Override // kt4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((u41) obj).setInOutOffset(f);
                break;
            case 1:
                nw6 nw6Var = (nw6) obj;
                nw6Var.R = f;
                nw6Var.invalidate();
                break;
            default:
                nw6 nw6Var2 = (nw6) obj;
                nw6Var2.Q = f;
                nw6Var2.invalidate();
                break;
        }
    }
}
