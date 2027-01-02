// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qc7 extends d81 {
    public final /* synthetic */ rd7 e;

    public qc7(rd7 rd7Var) {
        this.e = rd7Var;
    }

    @Override // d81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // d81
    public final void e(int i, Object obj, qjf qjfVar) {
        this.e.getMessagesStorage().a.b(new mc7(i, (e) qjfVar, (byte) 1));
    }

    @Override // d81
    public final void f(int i, Object obj, long j, c81 c81Var) {
        p9e p9eVar = new p9e();
        p9eVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(p9eVar, new nc7(c81Var, (byte) 1));
    }

    @Override // d81
    public final void g(int i, Object obj, Object obj2) {
        hg7.c0(i).a.b(new wz2(i, obj2, (byte) 27));
    }

    @Override // d81
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
