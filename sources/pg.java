// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ long c;

    public /* synthetic */ pg(xjf xjfVar, long j, byte b) {
        this.a = b;
        this.b = xjfVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(Long.valueOf(j));
                break;
            default:
                xjfVar.a(Long.valueOf(j));
                break;
        }
    }
}
