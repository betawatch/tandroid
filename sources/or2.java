// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class or2 implements xy2 {
    public static final or2 b = new or2(0);
    public static final or2 c = new or2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ or2(byte b2) {
        this.a = b2;
    }

    @Override // xy2
    public final kz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return y44.a;
        }
    }

    @Override // xy2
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
