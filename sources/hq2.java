// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hq2 implements kx2 {
    public static final hq2 b = new hq2(0);
    public static final hq2 c = new hq2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ hq2(byte b2) {
        this.a = b2;
    }

    @Override // kx2
    public final xx2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return g34.a;
        }
    }

    @Override // kx2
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
