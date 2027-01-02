// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5f b;
    public final /* synthetic */ long c;

    public /* synthetic */ i5f(t5f t5fVar, long j, byte b) {
        this.a = b;
        this.b = t5fVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t5f t5fVar = this.b;
        switch (b) {
            case 0:
                t5fVar.c.put(j, 0);
                t5fVar.getNotificationCenter().k(jq7.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                t5fVar.o(0, j, false);
                break;
        }
    }
}
