// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4g implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ n4g b;
    public final /* synthetic */ m4g c;
    public final /* synthetic */ b4g d;

    public /* synthetic */ l4g(n4g n4gVar, b4g b4gVar, m4g m4gVar) {
        this.b = n4gVar;
        this.d = b4gVar;
        this.c = m4gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b4g b4gVar = this.d;
        m4g m4gVar = this.c;
        n4g n4gVar = this.b;
        switch (b) {
            case 0:
                if (b4gVar == null) {
                    if (m4gVar.e == null) {
                        n4gVar.e(m4gVar);
                        break;
                    } else {
                        n4gVar.c(m4gVar);
                        break;
                    }
                } else {
                    n4gVar.a(m4gVar, b4gVar);
                    break;
                }
            default:
                n4gVar.a(m4gVar, b4gVar);
                break;
        }
    }

    public /* synthetic */ l4g(n4g n4gVar, m4g m4gVar, b4g b4gVar) {
        this.b = n4gVar;
        this.c = m4gVar;
        this.d = b4gVar;
    }
}
