// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm4 b;
    public final /* synthetic */ pk9 c;

    public /* synthetic */ sm4(xm4 xm4Var, pk9 pk9Var, byte b) {
        this.a = b;
        this.b = xm4Var;
        this.c = pk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk9 pk9Var = this.c;
        xm4 xm4Var = this.b;
        xm4Var.getClass();
        switch (b) {
            case 0:
                pm.i3(new sm4(xm4Var, pk9Var, (byte) 1), 320L);
                break;
            default:
                pk9Var.a(new ol3(xm4Var, (byte) 9));
                break;
        }
    }
}
