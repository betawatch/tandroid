// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4c b;

    public /* synthetic */ l3c(c4c c4cVar, byte b) {
        this.a = b;
        this.b = c4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c4c c4cVar = this.b;
        switch (b) {
            case 0:
                if (c4cVar.i()) {
                    c4cVar.j();
                    break;
                }
                break;
            default:
                s3c s3cVar = c4cVar.K;
                s3cVar.C1(true);
                q3c q3cVar = c4cVar.y;
                q3cVar.C1(true);
                c4cVar.N.a(true, true);
                gl.W3(q3cVar);
                gl.W3(s3cVar);
                break;
        }
    }
}
