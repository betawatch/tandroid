// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ty9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz9 b;
    public final /* synthetic */ fz9 c;

    public /* synthetic */ ty9(iz9 iz9Var, fz9 fz9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = iz9Var;
        this.c = fz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                iz9 iz9Var = this.b;
                fz9 fz9Var = this.c;
                cie cieVar = iz9Var.e;
                long j = fz9Var.a;
                synchronized (cieVar) {
                    cieVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ ty9(iz9 iz9Var, fz9 fz9Var, int i, byte b) {
        this.a = b;
        this.b = iz9Var;
        this.c = fz9Var;
    }
}
