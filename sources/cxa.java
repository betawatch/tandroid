// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ cxa(t0b t0bVar, int i, byte b) {
        this.a = b;
        this.b = t0bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t0b t0bVar = this.b;
        switch (b) {
            case 0:
                t0bVar.a1(i, t0bVar.c1, t0bVar.k1);
                break;
            case 1:
                t0bVar.t1(i, false);
                break;
            case 2:
                t0bVar.u1(i);
                break;
            case 3:
                t0bVar.b1(i, t0bVar.c1, t0bVar.k1);
                break;
            default:
                t0bVar.u1(i);
                break;
        }
    }
}
