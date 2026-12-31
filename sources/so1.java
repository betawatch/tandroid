// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ s8d c;

    public /* synthetic */ so1(wu1 wu1Var, s8d s8dVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.presentFragment(wu1.ra(s8dVar.id));
                break;
            default:
                wu1Var.Na(s8dVar);
                break;
        }
    }
}
