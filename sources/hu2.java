// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hu2 implements o13 {
    public static final hu2 b = new hu2(0);
    public static final hu2 c = new hu2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ hu2(byte b2) {
        this.a = b2;
    }

    @Override // o13
    public final b23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return o94.a;
        }
    }

    @Override // o13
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
