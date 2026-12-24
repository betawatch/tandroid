// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r45 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ h9a c;
    public final /* synthetic */ x45 d;

    public r45(x45 x45Var, h9a h9aVar) {
        this.d = x45Var;
        this.c = h9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h9a h9aVar = this.c;
        int scrollX = h9aVar.getScrollX();
        int scrollY = h9aVar.getScrollY();
        x45 x45Var = this.d;
        x45Var.k = (scrollX - this.a) + x45Var.k;
        x45Var.l = (scrollY - this.b) + x45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        x45Var.g++;
    }
}
