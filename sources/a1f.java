// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a1f implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c1f b;
    public final /* synthetic */ b1f c;
    public final /* synthetic */ q0f d;

    public /* synthetic */ a1f(c1f c1fVar, q0f q0fVar, b1f b1fVar) {
        this.b = c1fVar;
        this.d = q0fVar;
        this.c = b1fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q0f q0fVar = this.d;
        b1f b1fVar = this.c;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                if (q0fVar == null) {
                    if (b1fVar.e == null) {
                        c1fVar.e(b1fVar);
                        break;
                    } else {
                        c1fVar.c(b1fVar);
                        break;
                    }
                } else {
                    c1fVar.a(b1fVar, q0fVar);
                    break;
                }
            default:
                c1fVar.a(b1fVar, q0fVar);
                break;
        }
    }

    public /* synthetic */ a1f(c1f c1fVar, b1f b1fVar, q0f q0fVar) {
        this.b = c1fVar;
        this.c = b1fVar;
        this.d = q0fVar;
    }
}
