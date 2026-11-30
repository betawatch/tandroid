// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpa b;

    public /* synthetic */ cx0(mpa mpaVar, byte b) {
        this.a = b;
        this.b = mpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mpa mpaVar = this.b;
        switch (b) {
            case 0:
                mpaVar.a(true);
                break;
            case 1:
                mpaVar.a(true);
                break;
            case 2:
                if (!mpaVar.I && mpaVar.U) {
                    mpaVar.c();
                    break;
                }
                break;
            default:
                mpaVar.a(true);
                break;
        }
    }
}
