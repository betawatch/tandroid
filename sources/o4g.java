// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4g implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ q4g b;
    public final /* synthetic */ p4g c;
    public final /* synthetic */ e4g d;

    public /* synthetic */ o4g(q4g q4gVar, e4g e4gVar, p4g p4gVar) {
        this.b = q4gVar;
        this.d = e4gVar;
        this.c = p4gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4g e4gVar = this.d;
        p4g p4gVar = this.c;
        q4g q4gVar = this.b;
        switch (b) {
            case 0:
                if (e4gVar == null) {
                    if (p4gVar.e == null) {
                        q4gVar.e(p4gVar);
                        break;
                    } else {
                        q4gVar.c(p4gVar);
                        break;
                    }
                } else {
                    q4gVar.a(p4gVar, e4gVar);
                    break;
                }
            default:
                q4gVar.a(p4gVar, e4gVar);
                break;
        }
    }

    public /* synthetic */ o4g(q4g q4gVar, p4g p4gVar, e4g e4gVar) {
        this.b = q4gVar;
        this.c = p4gVar;
        this.d = e4gVar;
    }
}
