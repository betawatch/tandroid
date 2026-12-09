// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s35 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ k6a c;
    public final /* synthetic */ y35 d;

    public s35(y35 y35Var, k6a k6aVar) {
        this.d = y35Var;
        this.c = k6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6a k6aVar = this.c;
        int scrollX = k6aVar.getScrollX();
        int scrollY = k6aVar.getScrollY();
        y35 y35Var = this.d;
        y35Var.k = (scrollX - this.a) + y35Var.k;
        y35Var.l = (scrollY - this.b) + y35Var.l;
        this.a = scrollX;
        this.b = scrollY;
        y35Var.g++;
    }
}
