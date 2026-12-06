// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob2 b;

    public /* synthetic */ bb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                ob2Var.d0 = true;
                ob2Var.h0();
                break;
            case 1:
                ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(ob2Var.a0));
                ob2Var.e0();
                break;
            case 2:
                ob2Var.g0(false);
                break;
            case 3:
                ob2Var.d0 = true;
                if (ob2Var.b.length() > 0) {
                    ob2Var.c0(ob2Var.b.getText().toString());
                }
                ob2Var.h0();
                break;
            case 4:
                ob2Var.e0();
                break;
            default:
                ob2Var.g0(true);
                break;
        }
    }
}
