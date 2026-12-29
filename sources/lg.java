// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ long c;

    public /* synthetic */ lg(ubf ubfVar, long j, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(Long.valueOf(j));
                break;
            default:
                ubfVar.a(Long.valueOf(j));
                break;
        }
    }
}
