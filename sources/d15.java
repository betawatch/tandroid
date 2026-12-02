// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
