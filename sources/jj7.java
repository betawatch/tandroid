// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jj7 extends v81 {
    public final /* synthetic */ mk7 e;

    public jj7(mk7 mk7Var) {
        this.e = mk7Var;
    }

    @Override // v81
    public final void e(int i, Object obj, nbf nbfVar) {
        this.e.getMessagesStorage().a.b(new hj7(i, (e) nbfVar, (byte) 0));
    }

    @Override // v81
    public final void f(int i, Object obj, long j, u81 u81Var) {
        pxd pxdVar = new pxd();
        pxdVar.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(pxdVar, new ij7(u81Var, (byte) 0));
    }

    @Override // v81
    public final void g(int i, Object obj, Object obj2) {
        cn7.c0(i).a.b(new l23(i, (fbd) obj2, (byte) 26));
    }

    @Override // v81
    public final boolean j(Object obj) {
        return false;
    }
}
