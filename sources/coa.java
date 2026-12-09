// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class coa implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ coa(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // glc
    public final void a(Object obj) {
        wx9 wx9Var;
        byte b = this.a;
        kra kraVar = this.b;
        leb lebVar = (leb) obj;
        switch (b) {
            case 0:
                kraVar.getClass();
                wx9Var = new wx9(kraVar, lebVar, (byte) 28);
                break;
            default:
                int[] iArr = kra.y2;
                wx9Var = new wx9(kraVar, lebVar, (byte) 28);
                break;
        }
        bm.g3(wx9Var, 100L);
    }
}
