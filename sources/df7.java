// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class df7 extends j81 {
    public final /* synthetic */ gg7 e;

    public df7(gg7 gg7Var) {
        this.e = gg7Var;
    }

    @Override // j81
    public final void e(int i, Object obj, rjf rjfVar) {
        this.e.getMessagesStorage().a.b(new bf7(i, (e) rjfVar, (byte) 0));
    }

    @Override // j81
    public final void f(int i, Object obj, long j, i81 i81Var) {
        r6e r6eVar = new r6e();
        r6eVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(r6eVar, new cf7(i81Var, (byte) 0));
    }

    @Override // j81
    public final void g(int i, Object obj, Object obj2) {
        wi7.c0(i).a.b(new w03(i, (ijd) obj2, (byte) 26));
    }

    @Override // j81
    public final boolean j(Object obj) {
        return false;
    }
}
