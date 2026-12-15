// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d45 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ g7a c;
    public final /* synthetic */ j45 d;

    public d45(j45 j45Var, g7a g7aVar) {
        this.d = j45Var;
        this.c = g7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g7a g7aVar = this.c;
        int scrollX = g7aVar.getScrollX();
        int scrollY = g7aVar.getScrollY();
        j45 j45Var = this.d;
        j45Var.k = (scrollX - this.a) + j45Var.k;
        j45Var.l = (scrollY - this.b) + j45Var.l;
        this.a = scrollX;
        this.b = scrollY;
        j45Var.g++;
    }
}
