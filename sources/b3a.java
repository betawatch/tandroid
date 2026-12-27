// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class b3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3a b;

    public /* synthetic */ b3a(d3a d3aVar, byte b) {
        this.a = b;
        this.b = d3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d3a d3aVar = this.b;
        switch (b) {
            case 0:
                d3aVar.g(false);
                break;
            default:
                q28.f(d3aVar.c).k(q28.n5, new Object[0]);
                break;
        }
    }
}
