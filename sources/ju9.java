// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ju9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ju9(yc9 yc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = yc9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yc9 yc9Var = this.b;
        switch (b) {
            case 0:
                ((tu9) yc9Var.b).h(exc);
                break;
            default:
                tu9 tu9Var = (tu9) yc9Var.b;
                tu9Var.m.a("recording segment interrupted in state=".concat(dn9.A(tu9Var.b0)), exc);
                int i = tu9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        tu9Var.E = true;
                        break;
                    }
                } else {
                    tu9Var.q();
                    break;
                }
                break;
        }
    }
}
