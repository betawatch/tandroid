// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gn6(on6 on6Var, int i, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gn6(on6Var, i, (byte) 1));
                break;
            case 1:
                on6Var.z(i);
                break;
            default:
                on6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
