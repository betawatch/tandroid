// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ long c;

    public /* synthetic */ kf(mkc mkcVar, long j, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(Long.valueOf(j));
                break;
            default:
                mkcVar.a(Long.valueOf(j));
                break;
        }
    }
}
