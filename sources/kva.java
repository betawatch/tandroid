// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lva b;
    public final /* synthetic */ long c;

    public /* synthetic */ kva(lva lvaVar, long j, byte b) {
        this.a = b;
        this.b = lvaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.q.c0(lvaVar.b, lvaVar.c, this.c, true, true, lvaVar.n);
                break;
            default:
                lvaVar.q.c0(lvaVar.b, lvaVar.c, this.c, true, true, lvaVar.n);
                break;
        }
    }
}
