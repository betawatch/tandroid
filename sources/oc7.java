// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oc7 extends d81 {
    public final /* synthetic */ rd7 e;

    public oc7(rd7 rd7Var) {
        this.e = rd7Var;
    }

    @Override // d81
    public final void e(int i, Object obj, qjf qjfVar) {
        this.e.getMessagesStorage().a.b(new mc7(i, (e) qjfVar, (byte) 0));
    }

    @Override // d81
    public final void f(int i, Object obj, long j, c81 c81Var) {
        w6e w6eVar = new w6e();
        w6eVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(w6eVar, new nc7(c81Var, (byte) 0));
    }

    @Override // d81
    public final void g(int i, Object obj, Object obj2) {
        hg7.c0(i).a.b(new wz2(i, (mjd) obj2, (byte) 26));
    }

    @Override // d81
    public final boolean j(Object obj) {
        return false;
    }
}
