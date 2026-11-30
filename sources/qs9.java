// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ qs9(du8 du8Var, Exception exc, byte b) {
        this.a = b;
        this.b = du8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        du8 du8Var = this.b;
        switch (b) {
            case 0:
                ((at9) du8Var.b).h(exc);
                break;
            default:
                at9 at9Var = (at9) du8Var.b;
                at9Var.m.a("recording segment interrupted in state=".concat(jl9.A(at9Var.b0)), exc);
                int i = at9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        at9Var.E = true;
                        break;
                    }
                } else {
                    at9Var.q();
                    break;
                }
                break;
        }
    }
}
