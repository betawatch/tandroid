// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ i3a c;
    public final /* synthetic */ j15 d;

    public d15(j15 j15Var, i3a i3aVar) {
        this.d = j15Var;
        this.c = i3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i3a i3aVar = this.c;
        int scrollX = i3aVar.getScrollX();
        int scrollY = i3aVar.getScrollY();
        j15 j15Var = this.d;
        j15Var.k = (scrollX - this.a) + j15Var.k;
        j15Var.l = (scrollY - this.b) + j15Var.l;
        this.a = scrollX;
        this.b = scrollY;
        j15Var.g++;
    }
}
