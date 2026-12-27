// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gob b;

    public /* synthetic */ dob(gob gobVar, byte b) {
        this.a = b;
        this.b = gobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gob gobVar = this.b;
        switch (b) {
            case 0:
                gobVar.u = false;
                gobVar.w = true;
                q28.f(gobVar.c).k(q28.G5, gobVar, Boolean.FALSE);
                break;
            case 1:
                gobVar.z = false;
                break;
            case 2:
                gobVar.k.clear();
                gobVar.d(true);
                break;
            default:
                q28.f(gobVar.c).k(q28.G5, gobVar);
                break;
        }
    }
}
