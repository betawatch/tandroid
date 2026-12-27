// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class spb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqb b;
    public final /* synthetic */ s63 c;

    public /* synthetic */ spb(kqb kqbVar, s63 s63Var, byte b) {
        this.a = b;
        this.b = kqbVar;
        this.c = s63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        s63 s63Var = this.c;
        kqb kqbVar = this.b;
        switch (b) {
            case 0:
                if (!kqbVar.i) {
                    kqbVar.f = s63Var;
                    kqbVar.a();
                    Runnable runnable2 = kqbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (s63Var != null) {
                    kqb.M = kqbVar.b;
                    kqb.N = s63Var;
                }
                if (!kqbVar.i) {
                    kqbVar.f = s63Var;
                    if (s63Var != null && (runnable = kqbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
