// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh2 b;

    public /* synthetic */ jh2(kh2 kh2Var, byte b) {
        this.a = b;
        this.b = kh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh2 kh2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = kh2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = kh2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
