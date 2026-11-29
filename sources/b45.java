// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class b45 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kfc b;

    public /* synthetic */ b45(kfc kfcVar, byte b) {
        this.a = b;
        this.b = kfcVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                kfcVar.a((v45) obj, (String) obj2);
                break;
            default:
                kfcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
