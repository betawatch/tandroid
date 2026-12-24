// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;
    public final /* synthetic */ int c;

    public /* synthetic */ lya(a2b a2bVar, int i, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                a2bVar.a1(i, a2bVar.c1, a2bVar.k1);
                break;
            case 1:
                a2bVar.t1(i, false);
                break;
            case 2:
                a2bVar.u1(i);
                break;
            case 3:
                a2bVar.b1(i, a2bVar.c1, a2bVar.k1);
                break;
            default:
                a2bVar.u1(i);
                break;
        }
    }
}
