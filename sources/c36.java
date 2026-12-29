// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h36 b;
    public final /* synthetic */ ndd c;
    public final /* synthetic */ long d;

    public /* synthetic */ c36(h36 h36Var, ndd nddVar, long j, byte b) {
        this.a = b;
        this.b = h36Var;
        this.c = nddVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ndd nddVar = this.c;
        h36 h36Var = this.b;
        switch (b) {
            case 0:
                mk7.w1(h36Var.a).o4(nddVar.users, false);
                xr0.b(h36Var.a).c(this.d, nddVar.bot_id, nddVar.query_id, false);
                break;
            default:
                mk7.w1(h36Var.a).o4(nddVar.users, false);
                xr0.b(h36Var.a).c(this.d, nddVar.bot_id, nddVar.query_id, false);
                break;
        }
    }
}
