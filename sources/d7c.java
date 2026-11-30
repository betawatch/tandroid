// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ggc b;
    public final /* synthetic */ String c;

    public /* synthetic */ d7c(ggc ggcVar, String str, byte b) {
        this.a = b;
        this.b = ggcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                ggcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                ggcVar.a(null, str);
                break;
            case 2:
                ggcVar.a(null, str);
                break;
            default:
                ggcVar.a(null, str);
                break;
        }
    }
}
