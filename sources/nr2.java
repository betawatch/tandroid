// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nr2 implements wy2 {
    public static final nr2 b = new nr2(0);
    public static final nr2 c = new nr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ nr2(byte b2) {
        this.a = b2;
    }

    @Override // wy2
    public final jz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return x44.a;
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
