// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;
    public final /* synthetic */ String c;

    public /* synthetic */ o7e(jhe jheVar, String str, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a(str, Boolean.FALSE);
                break;
            case 1:
                jheVar.a(null, str);
                break;
            case 2:
                jheVar.a(null, str);
                break;
            default:
                jheVar.a(null, str);
                break;
        }
    }
}
