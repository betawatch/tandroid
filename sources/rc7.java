// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rc7 extends d81 {
    public final /* synthetic */ rd7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc7(rd7 rd7Var) {
        super(3600000);
        this.e = rd7Var;
    }

    @Override // d81
    public final void e(int i, Object obj, qjf qjfVar) {
        hg7.c0(i).a.b(new wz2(i, qjfVar, (byte) 28));
    }

    @Override // d81
    public final void f(int i, Object obj, long j, c81 c81Var) {
        kxd kxdVar = new kxd();
        kxdVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(kxdVar, new mc((byte) 0), new zu4(c81Var, (byte) 21));
    }

    @Override // d81
    public final void g(int i, Object obj, Object obj2) {
        hg7.c0(i).a.b(new wz2(i, (ufd) obj2, (byte) 29));
    }

    @Override // d81
    public final boolean j(Object obj) {
        return false;
    }
}
