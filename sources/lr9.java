// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;
    public final /* synthetic */ xr9 c;

    public /* synthetic */ lr9(bs9 bs9Var, xr9 xr9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = bs9Var;
        this.c = xr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bs9 bs9Var = this.b;
                xr9 xr9Var = this.c;
                ((inb) bs9Var.e).c(xr9Var.a);
                return;
            case 1:
                bs9 bs9Var2 = this.b;
                xr9 xr9Var2 = this.c;
                ((inb) bs9Var2.e).c(xr9Var2.a);
                return;
            default:
                bs9 bs9Var3 = this.b;
                xr9 xr9Var3 = this.c;
                yr9 yr9Var = bs9Var3.e;
                long j = xr9Var3.a;
                inb inbVar = (inb) yr9Var;
                synchronized (inbVar) {
                    inbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ lr9(bs9 bs9Var, xr9 xr9Var, int i, byte b) {
        this.a = b;
        this.b = bs9Var;
        this.c = xr9Var;
    }
}
