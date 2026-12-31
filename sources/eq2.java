// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eq2 implements hx2 {
    public static final eq2 b = new eq2(0);
    public static final eq2 c = new eq2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ eq2(byte b2) {
        this.a = b2;
    }

    @Override // hx2
    public final ux2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return c44.a;
        }
    }

    @Override // hx2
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
