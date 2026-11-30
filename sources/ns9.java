// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ns9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ns9(at9 at9Var, Exception exc, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                at9Var.h(exc);
                break;
            case 1:
                at9Var.h(exc);
                break;
            case 2:
                at9Var.h(exc);
                break;
            default:
                at9Var.h(exc);
                break;
        }
    }
}
