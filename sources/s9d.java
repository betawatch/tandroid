// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s9d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ u9d b;
    public final /* synthetic */ t9d c;
    public final /* synthetic */ i9d d;

    public /* synthetic */ s9d(u9d u9dVar, i9d i9dVar, t9d t9dVar) {
        this.b = u9dVar;
        this.d = i9dVar;
        this.c = t9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i9d i9dVar = this.d;
        t9d t9dVar = this.c;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                if (i9dVar == null) {
                    if (t9dVar.e == null) {
                        u9dVar.e(t9dVar);
                        break;
                    } else {
                        u9dVar.c(t9dVar);
                        break;
                    }
                } else {
                    u9dVar.a(t9dVar, i9dVar);
                    break;
                }
            default:
                u9dVar.a(t9dVar, i9dVar);
                break;
        }
    }

    public /* synthetic */ s9d(u9d u9dVar, t9d t9dVar, i9d i9dVar) {
        this.b = u9dVar;
        this.c = t9dVar;
        this.d = i9dVar;
    }
}
