// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class or2 implements wy2 {
    public static final or2 b = new or2(0);
    public static final or2 c = new or2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ or2(byte b2) {
        this.a = b2;
    }

    @Override // wy2
    public final jz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return y44.a;
        }
    }

    @Override // wy2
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
