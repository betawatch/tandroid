// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;
    public final /* synthetic */ yz9 c;

    public /* synthetic */ nz9(c0a c0aVar, yz9 yz9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = c0aVar;
        this.c = yz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c0a c0aVar = this.b;
                yz9 yz9Var = this.c;
                ((vwb) c0aVar.e).c(yz9Var.a);
                return;
            case 1:
                c0a c0aVar2 = this.b;
                yz9 yz9Var2 = this.c;
                ((vwb) c0aVar2.e).c(yz9Var2.a);
                return;
            default:
                c0a c0aVar3 = this.b;
                yz9 yz9Var3 = this.c;
                zz9 zz9Var = c0aVar3.e;
                long j = yz9Var3.a;
                vwb vwbVar = (vwb) zz9Var;
                synchronized (vwbVar) {
                    vwbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ nz9(c0a c0aVar, yz9 yz9Var, int i, byte b) {
        this.a = b;
        this.b = c0aVar;
        this.c = yz9Var;
    }
}
