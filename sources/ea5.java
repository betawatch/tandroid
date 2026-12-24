// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ea5 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ sga c;
    public final /* synthetic */ ka5 d;

    public ea5(ka5 ka5Var, sga sgaVar) {
        this.d = ka5Var;
        this.c = sgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sga sgaVar = this.c;
        int scrollX = sgaVar.getScrollX();
        int scrollY = sgaVar.getScrollY();
        ka5 ka5Var = this.d;
        ka5Var.k = (scrollX - this.a) + ka5Var.k;
        ka5Var.l = (scrollY - this.b) + ka5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ka5Var.g++;
    }
}
