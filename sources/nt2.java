// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nt2 implements v03 {
    public static final nt2 b = new nt2(0);
    public static final nt2 c = new nt2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ nt2(byte b2) {
        this.a = b2;
    }

    @Override // v03
    public final i13 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return o84.a;
        }
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
