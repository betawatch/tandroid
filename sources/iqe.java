// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class iqe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rqe b;

    public /* synthetic */ iqe(rqe rqeVar, byte b) {
        this.a = b;
        this.b = rqeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rqe rqeVar = this.b;
        switch (b) {
            case 0:
                rqeVar.x();
                break;
            case 1:
                pqe pqeVar = rqeVar.Q;
                if (pqeVar != null) {
                    long j = pqeVar.a;
                    if (j > 0) {
                        rqeVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                kqe kqeVar = rqeVar.a;
                if (kqeVar != null) {
                    kqeVar.g0();
                    break;
                }
                break;
            default:
                kqe kqeVar2 = rqeVar.a;
                if (kqeVar2 != null) {
                    kqeVar2.u();
                    break;
                }
                break;
        }
    }
}
