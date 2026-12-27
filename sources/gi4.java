// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class gi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ pi4 c;

    public /* synthetic */ gi4(String str, pi4 pi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = pi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi4 pi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                mi4.h(str).b(pi4Var);
                break;
            default:
                ri4 h = mi4.h(str);
                h.c();
                h.l = pi4Var;
                h.d();
                break;
        }
    }
}
