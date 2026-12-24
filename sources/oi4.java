// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xi4 c;

    public /* synthetic */ oi4(String str, xi4 xi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = xi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi4 xi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ui4.h(str).b(xi4Var);
                break;
            default:
                zi4 h = ui4.h(str);
                h.c();
                h.l = xi4Var;
                h.d();
                break;
        }
    }
}
