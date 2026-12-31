// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;
    public final /* synthetic */ int c;

    public /* synthetic */ bja(tla tlaVar, int i, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.b1(i, tlaVar.c1, tlaVar.k1);
                break;
            case 1:
                tlaVar.u1(i, false);
                break;
            case 2:
                tlaVar.v1(i);
                break;
            case 3:
                tlaVar.c1(i, tlaVar.c1, tlaVar.k1);
                break;
            default:
                tlaVar.v1(i);
                break;
        }
    }
}
