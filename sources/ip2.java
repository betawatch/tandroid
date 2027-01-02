// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ip2 implements iw2 {
    public static final ip2 b = new ip2(0);
    public static final ip2 c = new ip2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ ip2(byte b2) {
        this.a = b2;
    }

    @Override // iw2
    public final uw2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return j24.a;
        }
    }

    @Override // iw2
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
