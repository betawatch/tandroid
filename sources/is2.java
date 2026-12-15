// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class is2 implements qz2 {
    public static final is2 b = new is2(0);
    public static final is2 c = new is2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ is2(byte b2) {
        this.a = b2;
    }

    @Override // qz2
    public final d03 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return v54.a;
        }
    }

    @Override // qz2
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
