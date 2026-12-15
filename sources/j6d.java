// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j6d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l6d b;
    public final /* synthetic */ k6d c;
    public final /* synthetic */ z5d d;

    public /* synthetic */ j6d(l6d l6dVar, z5d z5dVar, k6d k6dVar) {
        this.b = l6dVar;
        this.d = z5dVar;
        this.c = k6dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z5d z5dVar = this.d;
        k6d k6dVar = this.c;
        l6d l6dVar = this.b;
        switch (b) {
            case 0:
                if (z5dVar == null) {
                    if (k6dVar.e == null) {
                        l6dVar.e(k6dVar);
                        break;
                    } else {
                        l6dVar.c(k6dVar);
                        break;
                    }
                } else {
                    l6dVar.a(k6dVar, z5dVar);
                    break;
                }
            default:
                l6dVar.a(k6dVar, z5dVar);
                break;
        }
    }

    public /* synthetic */ j6d(l6d l6dVar, k6d k6dVar, z5d z5dVar) {
        this.b = l6dVar;
        this.c = k6dVar;
        this.d = z5dVar;
    }
}
