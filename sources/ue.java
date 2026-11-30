// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh7 b;

    public /* synthetic */ ue(mh7 mh7Var, byte b) {
        this.a = b;
        this.b = mh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mh7 mh7Var = this.b;
        switch (b) {
            case 0:
                mh7Var.A(false);
                break;
            case 1:
                mh7Var.A(false);
                break;
            default:
                mh7Var.A(true);
                break;
        }
    }
}
