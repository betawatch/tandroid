// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e68 b;
    public final /* synthetic */ oy c;

    public /* synthetic */ c68(e68 e68Var, oy oyVar, byte b) {
        this.a = b;
        this.b = e68Var;
        this.c = oyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.p(oyVar, true);
                break;
            default:
                e68Var.f.f(new c68(e68Var, oyVar, (byte) 0));
                break;
        }
    }
}
