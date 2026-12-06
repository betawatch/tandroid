// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ u4b(v4b v4bVar, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.q.c0(v4bVar.b, v4bVar.c, this.c, true, true, v4bVar.n);
                break;
            default:
                v4bVar.q.c0(v4bVar.b, v4bVar.c, this.c, true, true, v4bVar.n);
                break;
        }
    }
}
