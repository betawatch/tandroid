// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i45 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ m7a c;
    public final /* synthetic */ o45 d;

    public i45(o45 o45Var, m7a m7aVar) {
        this.d = o45Var;
        this.c = m7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m7a m7aVar = this.c;
        int scrollX = m7aVar.getScrollX();
        int scrollY = m7aVar.getScrollY();
        o45 o45Var = this.d;
        o45Var.k = (scrollX - this.a) + o45Var.k;
        o45Var.l = (scrollY - this.b) + o45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        o45Var.g++;
    }
}
