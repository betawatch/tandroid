// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ h3a c;
    public final /* synthetic */ k15 d;

    public e15(k15 k15Var, h3a h3aVar) {
        this.d = k15Var;
        this.c = h3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h3a h3aVar = this.c;
        int scrollX = h3aVar.getScrollX();
        int scrollY = h3aVar.getScrollY();
        k15 k15Var = this.d;
        k15Var.k = (scrollX - this.a) + k15Var.k;
        k15Var.l = (scrollY - this.b) + k15Var.l;
        this.a = scrollX;
        this.b = scrollY;
        k15Var.g++;
    }
}
