// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gq2 implements ix2 {
    public static final gq2 b = new gq2(0);
    public static final gq2 c = new gq2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ gq2(byte b2) {
        this.a = b2;
    }

    @Override // ix2
    public final vx2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return d34.a;
        }
    }

    @Override // ix2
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
