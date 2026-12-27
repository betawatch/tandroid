// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3e b;

    public /* synthetic */ h3e(z3e z3eVar, byte b) {
        this.a = b;
        this.b = z3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z3e z3eVar = this.b;
        switch (b) {
            case 0:
                if (z3eVar.i()) {
                    z3eVar.j();
                    break;
                }
                break;
            default:
                p3e p3eVar = z3eVar.N;
                p3eVar.I1(true);
                n3e n3eVar = z3eVar.y;
                n3eVar.I1(true);
                z3eVar.Q.a(true, true);
                an.a4(n3eVar);
                an.a4(p3eVar);
                break;
        }
    }
}
