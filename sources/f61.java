// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h61 b;
    public final /* synthetic */ g61 c;

    public /* synthetic */ f61(h61 h61Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = h61Var;
        this.c = g61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        g61 g61Var = this.c;
        h61 h61Var = this.b;
        switch (b) {
            case 0:
                h61Var.a.post(new f61(h61Var, g61Var, b2));
                break;
            default:
                h61Var.f0 = false;
                ea2 ea2Var = h61Var.a;
                ea2Var.getMessageObject().N0 = true;
                g61Var.f.clear();
                ea2Var.invalidate();
                break;
        }
    }
}
