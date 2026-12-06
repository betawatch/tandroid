// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d9c b;

    public /* synthetic */ m8c(d9c d9cVar, byte b) {
        this.a = b;
        this.b = d9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                if (d9cVar.i()) {
                    d9cVar.j();
                    break;
                }
                break;
            default:
                t8c t8cVar = d9cVar.K;
                t8cVar.G1(true);
                r8c r8cVar = d9cVar.y;
                r8cVar.G1(true);
                d9cVar.N.a(true, true);
                ul.X3(r8cVar);
                ul.X3(t8cVar);
                break;
        }
    }
}
