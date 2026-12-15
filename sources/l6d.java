// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l6d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ n6d b;
    public final /* synthetic */ m6d c;
    public final /* synthetic */ b6d d;

    public /* synthetic */ l6d(n6d n6dVar, b6d b6dVar, m6d m6dVar) {
        this.b = n6dVar;
        this.d = b6dVar;
        this.c = m6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b6d b6dVar = this.d;
        m6d m6dVar = this.c;
        n6d n6dVar = this.b;
        switch (b) {
            case 0:
                if (b6dVar == null) {
                    if (m6dVar.e == null) {
                        n6dVar.e(m6dVar);
                        break;
                    } else {
                        n6dVar.c(m6dVar);
                        break;
                    }
                } else {
                    n6dVar.a(m6dVar, b6dVar);
                    break;
                }
            default:
                n6dVar.a(m6dVar, b6dVar);
                break;
        }
    }

    public /* synthetic */ l6d(n6d n6dVar, m6d m6dVar, b6d b6dVar) {
        this.b = n6dVar;
        this.c = m6dVar;
        this.d = b6dVar;
    }
}
