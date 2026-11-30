// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u11 extends wl4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ u11(byte b) {
        this.a = b;
    }

    @Override // wl4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a21) obj).inOutOffset;
            case 1:
                return ((ql6) obj).O;
            default:
                return ((ql6) obj).N;
        }
    }

    @Override // wl4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((a21) obj).setInOutOffset(f);
                break;
            case 1:
                ql6 ql6Var = (ql6) obj;
                ql6Var.O = f;
                ql6Var.invalidate();
                break;
            default:
                ql6 ql6Var2 = (ql6) obj;
                ql6Var2.N = f;
                ql6Var2.invalidate();
                break;
        }
    }
}
