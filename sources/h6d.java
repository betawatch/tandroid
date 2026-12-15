// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h6d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ j6d b;
    public final /* synthetic */ i6d c;
    public final /* synthetic */ x5d d;

    public /* synthetic */ h6d(j6d j6dVar, x5d x5dVar, i6d i6dVar) {
        this.b = j6dVar;
        this.d = x5dVar;
        this.c = i6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x5d x5dVar = this.d;
        i6d i6dVar = this.c;
        j6d j6dVar = this.b;
        switch (b) {
            case 0:
                if (x5dVar == null) {
                    if (i6dVar.e == null) {
                        j6dVar.e(i6dVar);
                        break;
                    } else {
                        j6dVar.c(i6dVar);
                        break;
                    }
                } else {
                    j6dVar.a(i6dVar, x5dVar);
                    break;
                }
            default:
                j6dVar.a(i6dVar, x5dVar);
                break;
        }
    }

    public /* synthetic */ h6d(j6d j6dVar, i6d i6dVar, x5d x5dVar) {
        this.b = j6dVar;
        this.c = i6dVar;
        this.d = x5dVar;
    }
}
