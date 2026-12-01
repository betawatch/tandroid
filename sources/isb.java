// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksb b;
    public final /* synthetic */ jsb c;

    public /* synthetic */ isb(ksb ksbVar, jsb jsbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
        this.c = jsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jsb jsbVar = this.c;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.a(jsbVar);
                break;
            case 1:
                ksbVar.a(jsbVar);
                break;
            default:
                ksbVar.a(jsbVar);
                break;
        }
    }
}
