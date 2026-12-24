// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ky7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ky7(vy7 vy7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = vy7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        vy7 vy7Var = this.b;
        switch (b) {
            case 0:
                vy7Var.G = j2;
                vy7Var.H = j;
                break;
            default:
                vy7Var.i(j2, j);
                break;
        }
    }
}
