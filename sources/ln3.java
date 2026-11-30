// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ ngc c;

    public /* synthetic */ ln3(ngc ngcVar, String str) {
        this.c = ngcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ngcVar.a(str);
                break;
            default:
                hl.d3(new c39(ngcVar, g29.c(str, hl.M(240.0f), d54.c, 0.75f, null), (byte) 5));
                break;
        }
    }

    public /* synthetic */ ln3(String str, ngc ngcVar) {
        this.b = str;
        this.c = ngcVar;
    }
}
