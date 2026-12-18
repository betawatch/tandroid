// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsb b;

    public /* synthetic */ gb8(vsb vsbVar, byte b) {
        this.a = b;
        this.b = vsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vsb vsbVar = this.b;
        switch (b) {
            case 0:
                xb8 xb8Var = vsbVar.S1;
                if (xb8Var != null) {
                    xb8Var.D0();
                    break;
                }
                break;
            default:
                vsbVar.i2.t1.setVisibility(8);
                break;
        }
    }
}
