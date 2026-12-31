// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed5 b;

    public /* synthetic */ dd5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ed5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                pm.i3(new dd5(ed5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ed5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ed5Var.b();
                break;
        }
    }
}
