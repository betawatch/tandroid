// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n75 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkc b;

    public /* synthetic */ n75(zkc zkcVar, byte b) {
        this.a = b;
        this.b = zkcVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                zkcVar.a((h85) obj, (String) obj2);
                break;
            default:
                zkcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
