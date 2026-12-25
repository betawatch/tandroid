// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykc b;

    public /* synthetic */ gkc(ykc ykcVar, byte b) {
        this.a = b;
        this.b = ykcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ykc ykcVar = this.b;
        switch (b) {
            case 0:
                if (ykcVar.i()) {
                    ykcVar.j();
                    break;
                }
                break;
            default:
                okc okcVar = ykcVar.N;
                okcVar.I1(true);
                mkc mkcVar = ykcVar.y;
                mkcVar.I1(true);
                ykcVar.Q.a(true, true);
                cn.Z3(mkcVar);
                cn.Z3(okcVar);
                break;
        }
    }
}
