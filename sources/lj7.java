// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lj7 extends v81 {
    public final /* synthetic */ mk7 e;

    public lj7(mk7 mk7Var) {
        this.e = mk7Var;
    }

    @Override // v81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // v81
    public final void e(int i, Object obj, nbf nbfVar) {
        this.e.getMessagesStorage().a.b(new hj7(i, (e) nbfVar, (byte) 1));
    }

    @Override // v81
    public final void f(int i, Object obj, long j, u81 u81Var) {
        i0e i0eVar = new i0e();
        i0eVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(i0eVar, new ij7(u81Var, (byte) 1));
    }

    @Override // v81
    public final void g(int i, Object obj, Object obj2) {
        cn7.c0(i).a.b(new l23(i, obj2, (byte) 27));
    }

    @Override // v81
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
