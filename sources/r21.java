// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r21 extends nn4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r21(byte b) {
        this.a = b;
    }

    @Override // nn4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((x21) obj).inOutOffset;
            case 1:
                return ((hn6) obj).O;
            default:
                return ((hn6) obj).N;
        }
    }

    @Override // nn4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((x21) obj).setInOutOffset(f);
                break;
            case 1:
                hn6 hn6Var = (hn6) obj;
                hn6Var.O = f;
                hn6Var.invalidate();
                break;
            default:
                hn6 hn6Var2 = (hn6) obj;
                hn6Var2.N = f;
                hn6Var2.invalidate();
                break;
        }
    }
}
