// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ou2 implements v13 {
    public static final ou2 b = new ou2(0);
    public static final ou2 c = new ou2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ ou2(byte b2) {
        this.a = b2;
    }

    @Override // v13
    public final i23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return t94.a;
        }
    }

    @Override // v13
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
