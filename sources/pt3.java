// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ cxc c;

    public /* synthetic */ pt3(cxc cxcVar, String str) {
        this.c = cxcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cxcVar.a(str);
                break;
            default:
                cn.g3(new jg9(cxcVar, lf9.c(str, cn.M(240.0f), rb4.c, 0.75f, null), (byte) 4));
                break;
        }
    }

    public /* synthetic */ pt3(String str, cxc cxcVar) {
        this.b = str;
        this.c = cxcVar;
    }
}
