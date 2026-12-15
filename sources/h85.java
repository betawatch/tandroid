// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h85 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmc b;

    public /* synthetic */ h85(vmc vmcVar, byte b) {
        this.a = b;
        this.b = vmcVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                vmcVar.a((b95) obj, (String) obj2);
                break;
            default:
                vmcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
