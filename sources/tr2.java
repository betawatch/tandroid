// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tr2 implements uy2 {
    public static final tr2 b = new tr2(0);
    public static final tr2 c = new tr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ tr2(byte b2) {
        this.a = b2;
    }

    @Override // uy2
    public final hz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return z54.a;
        }
    }

    @Override // uy2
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
