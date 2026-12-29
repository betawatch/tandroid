// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class db2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob2 b;

    public /* synthetic */ db2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                ob2Var.g0 = true;
                ob2Var.q0();
                break;
            case 1:
                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(ob2Var.d0));
                ob2Var.n0();
                break;
            case 2:
                ob2Var.p0(false);
                break;
            case 3:
                ob2Var.g0 = true;
                if (ob2Var.b.length() > 0) {
                    ob2Var.k0(ob2Var.b.getText().toString());
                }
                ob2Var.q0();
                break;
            case 4:
                ob2Var.n0();
                break;
            default:
                ob2Var.p0(true);
                break;
        }
    }
}
