// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2f implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ r2f b;
    public final /* synthetic */ q2f c;
    public final /* synthetic */ f2f d;

    public /* synthetic */ p2f(r2f r2fVar, f2f f2fVar, q2f q2fVar) {
        this.b = r2fVar;
        this.d = f2fVar;
        this.c = q2fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f2f f2fVar = this.d;
        q2f q2fVar = this.c;
        r2f r2fVar = this.b;
        switch (b) {
            case 0:
                if (f2fVar == null) {
                    if (q2fVar.e == null) {
                        r2fVar.e(q2fVar);
                        break;
                    } else {
                        r2fVar.c(q2fVar);
                        break;
                    }
                } else {
                    r2fVar.a(q2fVar, f2fVar);
                    break;
                }
            default:
                r2fVar.a(q2fVar, f2fVar);
                break;
        }
    }

    public /* synthetic */ p2f(r2f r2fVar, q2f q2fVar, f2f f2fVar) {
        this.b = r2fVar;
        this.c = q2fVar;
        this.d = f2fVar;
    }
}
