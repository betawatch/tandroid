// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g45 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ k7a c;
    public final /* synthetic */ m45 d;

    public g45(m45 m45Var, k7a k7aVar) {
        this.d = m45Var;
        this.c = k7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k7a k7aVar = this.c;
        int scrollX = k7aVar.getScrollX();
        int scrollY = k7aVar.getScrollY();
        m45 m45Var = this.d;
        m45Var.k = (scrollX - this.a) + m45Var.k;
        m45Var.l = (scrollY - this.b) + m45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        m45Var.g++;
    }
}
