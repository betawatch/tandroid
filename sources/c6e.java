// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c6e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;
    public final /* synthetic */ String c;

    public /* synthetic */ c6e(xfe xfeVar, String str, byte b) {
        this.a = b;
        this.b = xfeVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                xfeVar.a(str, Boolean.FALSE);
                break;
            case 1:
                xfeVar.a(null, str);
                break;
            case 2:
                xfeVar.a(null, str);
                break;
            default:
                xfeVar.a(null, str);
                break;
        }
    }
}
