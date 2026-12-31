// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ff7 extends j81 {
    public final /* synthetic */ gg7 e;

    public ff7(gg7 gg7Var) {
        this.e = gg7Var;
    }

    @Override // j81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // j81
    public final void e(int i, Object obj, rjf rjfVar) {
        this.e.getMessagesStorage().a.b(new bf7(i, (e) rjfVar, (byte) 1));
    }

    @Override // j81
    public final void f(int i, Object obj, long j, i81 i81Var) {
        k9e k9eVar = new k9e();
        k9eVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(k9eVar, new cf7(i81Var, (byte) 1));
    }

    @Override // j81
    public final void g(int i, Object obj, Object obj2) {
        wi7.c0(i).a.b(new w03(i, obj2, (byte) 27));
    }

    @Override // j81
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
