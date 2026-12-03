// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbb b;

    public /* synthetic */ nbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                qbbVar.u = false;
                qbbVar.w = true;
                es7.f(qbbVar.c).k(es7.A5, qbbVar, Boolean.FALSE);
                break;
            case 1:
                qbbVar.z = false;
                break;
            case 2:
                qbbVar.k.clear();
                qbbVar.d(true);
                break;
            default:
                es7.f(qbbVar.c).k(es7.A5, qbbVar);
                break;
        }
    }
}
