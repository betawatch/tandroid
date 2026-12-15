// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ipa implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;

    public /* synthetic */ ipa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        uy9 uy9Var;
        byte b = this.a;
        rsa rsaVar = this.b;
        wfb wfbVar = (wfb) obj;
        switch (b) {
            case 0:
                rsaVar.getClass();
                uy9Var = new uy9(rsaVar, wfbVar, (byte) 29);
                break;
            default:
                int[] iArr = rsa.y2;
                uy9Var = new uy9(rsaVar, wfbVar, (byte) 29);
                break;
        }
        bm.g3(uy9Var, 100L);
    }
}
