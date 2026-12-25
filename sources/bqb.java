// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rqb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ bqb(rqb rqbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = rqbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        rqb rqbVar = this.b;
        switch (b) {
            case 0:
                rqbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!rqbVar.i && i2 == rqbVar.h) {
                    if (rqbVar.m == i) {
                        rqbVar.m = -1;
                    }
                    rqbVar.A = false;
                    rqbVar.o();
                    break;
                }
                break;
        }
    }
}
