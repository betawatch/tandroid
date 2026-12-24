// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class egc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;
    public final /* synthetic */ String c;

    public /* synthetic */ egc(vpc vpcVar, String str, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                vpcVar.a(null, str);
                break;
            case 2:
                vpcVar.a(null, str);
                break;
            default:
                vpcVar.a(null, str);
                break;
        }
    }
}
