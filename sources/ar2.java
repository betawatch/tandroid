// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ar2 implements dy2 {
    public static final ar2 b = new ar2(0);
    public static final ar2 c = new ar2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ ar2(byte b2) {
        this.a = b2;
    }

    @Override // dy2
    public final qy2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return d44.a;
        }
    }

    @Override // dy2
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
