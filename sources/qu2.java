// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qu2 implements x13 {
    public static final qu2 b = new qu2(0);
    public static final qu2 c = new qu2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ qu2(byte b2) {
        this.a = b2;
    }

    @Override // x13
    public final k23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return v94.a;
        }
    }

    @Override // x13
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
