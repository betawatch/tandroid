// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iu2 implements p13 {
    public static final iu2 b = new iu2(0);
    public static final iu2 c = new iu2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ iu2(byte b2) {
        this.a = b2;
    }

    @Override // p13
    public final c23 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return p94.a;
        }
    }

    @Override // p13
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
