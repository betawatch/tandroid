// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kec b;

    public /* synthetic */ sdc(kec kecVar, byte b) {
        this.a = b;
        this.b = kecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kec kecVar = this.b;
        switch (b) {
            case 0:
                if (kecVar.i()) {
                    kecVar.j();
                    break;
                }
                break;
            default:
                aec aecVar = kecVar.K;
                aecVar.H1(true);
                ydc ydcVar = kecVar.y;
                ydcVar.H1(true);
                kecVar.N.a(true, true);
                bm.Z3(ydcVar);
                bm.Z3(aecVar);
                break;
        }
    }
}
