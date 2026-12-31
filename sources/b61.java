// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d61 b;
    public final /* synthetic */ c61 c;

    public /* synthetic */ b61(d61 d61Var, c61 c61Var, byte b) {
        this.a = b;
        this.b = d61Var;
        this.c = c61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        c61 c61Var = this.c;
        d61 d61Var = this.b;
        switch (b) {
            case 0:
                d61Var.a.post(new b61(d61Var, c61Var, b2));
                break;
            default:
                d61Var.f0 = false;
                s82 s82Var = d61Var.a;
                s82Var.getMessageObject().N0 = true;
                c61Var.f.clear();
                s82Var.invalidate();
                break;
        }
    }
}
