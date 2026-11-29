// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t21 extends zl4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t21(byte b) {
        this.a = b;
    }

    @Override // zl4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((z21) obj).inOutOffset;
            case 1:
                return ((hl6) obj).O;
            default:
                return ((hl6) obj).N;
        }
    }

    @Override // zl4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((z21) obj).setInOutOffset(f);
                break;
            case 1:
                hl6 hl6Var = (hl6) obj;
                hl6Var.O = f;
                hl6Var.invalidate();
                break;
            default:
                hl6 hl6Var2 = (hl6) obj;
                hl6Var2.N = f;
                hl6Var2.invalidate();
                break;
        }
    }
}
