// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gf7 extends j81 {
    public final /* synthetic */ gg7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf7(gg7 gg7Var) {
        super(3600000);
        this.e = gg7Var;
    }

    @Override // j81
    public final void e(int i, Object obj, rjf rjfVar) {
        wi7.c0(i).a.b(new w03(i, rjfVar, (byte) 28));
    }

    @Override // j81
    public final void f(int i, Object obj, long j, i81 i81Var) {
        fxd fxdVar = new fxd();
        fxdVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(fxdVar, new mc((byte) 0), new tw4(i81Var, (byte) 21));
    }

    @Override // j81
    public final void g(int i, Object obj, Object obj2) {
        wi7.c0(i).a.b(new w03(i, (rfd) obj2, (byte) 29));
    }

    @Override // j81
    public final boolean j(Object obj) {
        return false;
    }
}
