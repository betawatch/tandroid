// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gs2 implements nz2 {
    public static final gs2 b = new gs2(0);
    public static final gs2 c = new gs2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ gs2(byte b2) {
        this.a = b2;
    }

    @Override // nz2
    public final a03 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return t54.a;
        }
    }

    @Override // nz2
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
