// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rf0(dx4 dx4Var, Object obj, byte b) {
        this.a = b;
        this.b = dx4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        dx4 dx4Var = this.b;
        switch (b) {
            case 0:
                if (dx4Var.a == 0) {
                    dx4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = dx4Var.a - 1;
                dx4Var.a = i;
                if (i == 0) {
                    dx4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
