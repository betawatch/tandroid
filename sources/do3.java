// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ vhc c;

    public /* synthetic */ do3(vhc vhcVar, String str) {
        this.c = vhcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                vhcVar.a(str);
                break;
            default:
                gl.d3(new b49(vhcVar, k39.c(str, gl.M(240.0f), y54.c, 0.75f, null), (byte) 6));
                break;
        }
    }

    public /* synthetic */ do3(String str, vhc vhcVar) {
        this.b = str;
        this.c = vhcVar;
    }
}
