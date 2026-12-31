// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;
    public final /* synthetic */ uld c;
    public final /* synthetic */ long d;

    public /* synthetic */ sz5(wz5 wz5Var, uld uldVar, long j, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = uldVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uld uldVar = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                gg7.w1(wz5Var.a).o4(uldVar.users, false);
                pr0.b(wz5Var.a).c(this.d, uldVar.bot_id, uldVar.query_id, false);
                break;
            default:
                gg7.w1(wz5Var.a).o4(uldVar.users, false);
                pr0.b(wz5Var.a).c(this.d, uldVar.bot_id, uldVar.query_id, false);
                break;
        }
    }
}
