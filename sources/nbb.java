// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
