// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;
    public final /* synthetic */ String c;

    public /* synthetic */ lbc(qkc qkcVar, String str, byte b) {
        this.a = b;
        this.b = qkcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                qkcVar.a(null, str);
                break;
            case 2:
                qkcVar.a(null, str);
                break;
            default:
                qkcVar.a(null, str);
                break;
        }
    }
}
