// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d35 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ l2a c;
    public final /* synthetic */ j35 d;

    public d35(j35 j35Var, l2a l2aVar) {
        this.d = j35Var;
        this.c = l2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2a l2aVar = this.c;
        int scrollX = l2aVar.getScrollX();
        int scrollY = l2aVar.getScrollY();
        j35 j35Var = this.d;
        j35Var.k = (scrollX - this.a) + j35Var.k;
        j35Var.l = (scrollY - this.b) + j35Var.l;
        this.a = scrollX;
        this.b = scrollY;
        j35Var.g++;
    }
}
