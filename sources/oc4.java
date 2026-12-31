// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ vc4 c;

    public /* synthetic */ oc4(String str, vc4 vc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = vc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vc4 vc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                sc4.h(str).b(vc4Var);
                break;
            default:
                yc4 h = sc4.h(str);
                h.c();
                h.l = vc4Var;
                h.d();
                break;
        }
    }
}
