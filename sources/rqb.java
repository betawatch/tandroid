// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jrb b;
    public final /* synthetic */ t63 c;

    public /* synthetic */ rqb(jrb jrbVar, t63 t63Var, byte b) {
        this.a = b;
        this.b = jrbVar;
        this.c = t63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        t63 t63Var = this.c;
        jrb jrbVar = this.b;
        switch (b) {
            case 0:
                if (!jrbVar.i) {
                    jrbVar.f = t63Var;
                    jrbVar.a();
                    Runnable runnable2 = jrbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (t63Var != null) {
                    jrb.M = jrbVar.b;
                    jrb.N = t63Var;
                }
                if (!jrbVar.i) {
                    jrbVar.f = t63Var;
                    if (t63Var != null && (runnable = jrbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
