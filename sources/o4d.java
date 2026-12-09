// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ q4d b;
    public final /* synthetic */ p4d c;
    public final /* synthetic */ e4d d;

    public /* synthetic */ o4d(q4d q4dVar, e4d e4dVar, p4d p4dVar) {
        this.b = q4dVar;
        this.d = e4dVar;
        this.c = p4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4d e4dVar = this.d;
        p4d p4dVar = this.c;
        q4d q4dVar = this.b;
        switch (b) {
            case 0:
                if (e4dVar == null) {
                    if (p4dVar.e == null) {
                        q4dVar.e(p4dVar);
                        break;
                    } else {
                        q4dVar.c(p4dVar);
                        break;
                    }
                } else {
                    q4dVar.a(p4dVar, e4dVar);
                    break;
                }
            default:
                q4dVar.a(p4dVar, e4dVar);
                break;
        }
    }

    public /* synthetic */ o4d(q4d q4dVar, p4d p4dVar, e4d e4dVar) {
        this.b = q4dVar;
        this.c = p4dVar;
        this.d = e4dVar;
    }
}
