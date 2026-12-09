// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ena implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gna b;

    public /* synthetic */ ena(gna gnaVar, byte b) {
        this.a = b;
        this.b = gnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        gna gnaVar = this.b;
        switch (b) {
            case 0:
                gnaVar.post(new ena(gnaVar, b2));
                break;
            default:
                gnaVar.c0.N0 = true;
                gnaVar.I.clear();
                gnaVar.J.clear();
                gnaVar.K.clear();
                gnaVar.invalidate();
                break;
        }
    }
}
