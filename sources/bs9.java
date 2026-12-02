// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm8 b;

    public /* synthetic */ bs9(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 0));
                break;
            default:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 1));
                break;
        }
    }
}
