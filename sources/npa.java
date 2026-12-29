// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class npa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ npa(nsa nsaVar, int i, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.b1(i, nsaVar.c1, nsaVar.k1);
                break;
            case 1:
                nsaVar.u1(i, false);
                break;
            case 2:
                nsaVar.v1(i);
                break;
            case 3:
                nsaVar.c1(i, nsaVar.c1, nsaVar.k1);
                break;
            default:
                nsaVar.v1(i);
                break;
        }
    }
}
