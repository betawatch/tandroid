// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y35 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tg0(y35 y35Var, Object obj, byte b) {
        this.a = b;
        this.b = y35Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        y35 y35Var = this.b;
        switch (b) {
            case 0:
                if (y35Var.a == 0) {
                    y35Var.t(obj);
                    break;
                }
                break;
            default:
                int i = y35Var.a - 1;
                y35Var.a = i;
                if (i == 0) {
                    y35Var.t(obj);
                    break;
                }
                break;
        }
    }
}
