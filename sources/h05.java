// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h05 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ f2a c;
    public final /* synthetic */ n05 d;

    public h05(n05 n05Var, f2a f2aVar) {
        this.d = n05Var;
        this.c = f2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f2a f2aVar = this.c;
        int scrollX = f2aVar.getScrollX();
        int scrollY = f2aVar.getScrollY();
        n05 n05Var = this.d;
        n05Var.k = (scrollX - this.a) + n05Var.k;
        n05Var.l = (scrollY - this.b) + n05Var.l;
        this.a = scrollX;
        this.b = scrollY;
        n05Var.g++;
    }
}
