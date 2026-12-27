// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class d48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ d48(o48 o48Var, long j, long j2, byte b) {
        this.a = b;
        this.b = o48Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        o48 o48Var = this.b;
        switch (b) {
            case 0:
                o48Var.J = j2;
                o48Var.K = j;
                break;
            default:
                o48Var.i(j2, j);
                break;
        }
    }
}
