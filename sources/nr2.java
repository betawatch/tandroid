// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nr2 implements wy2 {
    public static final nr2 b = new nr2(0);
    public static final nr2 c = new nr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ nr2(byte b2) {
        this.a = b2;
    }

    @Override // wy2
    public final jz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return x44.a;
        }
    }

    @Override // wy2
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
