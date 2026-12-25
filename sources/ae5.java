// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ae5 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;

    public /* synthetic */ ae5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a((ue5) obj, (String) obj2);
                break;
            default:
                vwcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
