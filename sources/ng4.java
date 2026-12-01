// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh4 b;

    public /* synthetic */ ng4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                mh4Var.o0();
                break;
            default:
                mh4Var.n0();
                break;
        }
    }
}
