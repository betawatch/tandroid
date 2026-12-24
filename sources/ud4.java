// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ud4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ee4 c;

    public /* synthetic */ ud4(String str, ee4 ee4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ee4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee4 ee4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                be4.h(str).b(ee4Var);
                break;
            default:
                ge4 h = be4.h(str);
                h.c();
                h.l = ee4Var;
                h.d();
                break;
        }
    }
}
