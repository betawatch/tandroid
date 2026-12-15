// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
