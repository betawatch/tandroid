// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s41 extends pt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ s41(byte b) {
        this.a = b;
    }

    @Override // pt4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((y41) obj).inOutOffset;
            case 1:
                return ((rw6) obj).R;
            default:
                return ((rw6) obj).Q;
        }
    }

    @Override // pt4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((y41) obj).setInOutOffset(f);
                break;
            case 1:
                rw6 rw6Var = (rw6) obj;
                rw6Var.R = f;
                rw6Var.invalidate();
                break;
            default:
                rw6 rw6Var2 = (rw6) obj;
                rw6Var2.Q = f;
                rw6Var2.invalidate();
                break;
        }
    }
}
