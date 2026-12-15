// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmc b;
    public final /* synthetic */ String c;

    public /* synthetic */ pdc(vmc vmcVar, String str, byte b) {
        this.a = b;
        this.b = vmcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                vmcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                vmcVar.a(null, str);
                break;
            case 2:
                vmcVar.a(null, str);
                break;
            default:
                vmcVar.a(null, str);
                break;
        }
    }
}
