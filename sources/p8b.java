// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;

    public /* synthetic */ p8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.u = false;
                s8bVar.w = true;
                op7.f(s8bVar.c).k(op7.A5, s8bVar, Boolean.FALSE);
                break;
            case 1:
                s8bVar.z = false;
                break;
            case 2:
                s8bVar.k.clear();
                s8bVar.d(true);
                break;
            default:
                op7.f(s8bVar.c).k(op7.A5, s8bVar);
                break;
        }
    }
}
