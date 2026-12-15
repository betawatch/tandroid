// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kpa implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;

    public /* synthetic */ kpa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        wy9 wy9Var;
        byte b = this.a;
        tsa tsaVar = this.b;
        yfb yfbVar = (yfb) obj;
        switch (b) {
            case 0:
                tsaVar.getClass();
                wy9Var = new wy9(tsaVar, yfbVar, (byte) 29);
                break;
            default:
                int[] iArr = tsa.y2;
                wy9Var = new wy9(tsaVar, yfbVar, (byte) 29);
                break;
        }
        bm.g3(wy9Var, 100L);
    }
}
