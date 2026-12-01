// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ shc c;

    public /* synthetic */ eo3(shc shcVar, String str) {
        this.c = shcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                shcVar.a(str);
                break;
            default:
                gl.d3(new f49(shcVar, j39.c(str, gl.M(240.0f), z54.c, 0.75f, null), (byte) 5));
                break;
        }
    }

    public /* synthetic */ eo3(String str, shc shcVar) {
        this.b = str;
        this.c = shcVar;
    }
}
