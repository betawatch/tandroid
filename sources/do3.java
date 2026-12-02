// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
