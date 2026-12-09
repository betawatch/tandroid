// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke5 b;

    public /* synthetic */ je5(ke5 ke5Var, byte b) {
        this.a = b;
        this.b = ke5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ke5 ke5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ke5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new je5(ke5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ke5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ke5Var.b();
                break;
        }
    }
}
