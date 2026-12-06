// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sr2 implements bz2 {
    public static final sr2 b = new sr2(0);
    public static final sr2 c = new sr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ sr2(byte b2) {
        this.a = b2;
    }

    @Override // bz2
    public final oz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return c54.a;
        }
    }

    @Override // bz2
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
