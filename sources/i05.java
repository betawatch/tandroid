// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i05 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ g1a c;
    public final /* synthetic */ o05 d;

    public i05(o05 o05Var, g1a g1aVar) {
        this.d = o05Var;
        this.c = g1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1a g1aVar = this.c;
        int scrollX = g1aVar.getScrollX();
        int scrollY = g1aVar.getScrollY();
        o05 o05Var = this.d;
        o05Var.k = (scrollX - this.a) + o05Var.k;
        o05Var.l = (scrollY - this.b) + o05Var.l;
        this.a = scrollX;
        this.b = scrollY;
        o05Var.g++;
    }
}
