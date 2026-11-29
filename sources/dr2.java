// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dr2 implements fy2 {
    public static final dr2 b = new dr2(0);
    public static final dr2 c = new dr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ dr2(byte b2) {
        this.a = b2;
    }

    @Override // fy2
    public final sy2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return z34.a;
        }
    }

    @Override // fy2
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
