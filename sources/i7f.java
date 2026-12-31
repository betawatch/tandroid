// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i7f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7f b;

    public /* synthetic */ i7f(z7f z7fVar, byte b) {
        this.a = b;
        this.b = z7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z7f z7fVar = this.b;
        switch (b) {
            case 0:
                if (z7fVar.i()) {
                    z7fVar.j();
                    break;
                }
                break;
            default:
                q7f q7fVar = z7fVar.N;
                q7fVar.I1(true);
                o7f o7fVar = z7fVar.y;
                o7fVar.I1(true);
                z7fVar.Q.a(true, true);
                pm.a4(o7fVar);
                pm.a4(q7fVar);
                break;
        }
    }
}
