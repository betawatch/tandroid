// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mj7 extends v81 {
    public final /* synthetic */ mk7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj7(mk7 mk7Var) {
        super(3600000);
        this.e = mk7Var;
    }

    @Override // v81
    public final void e(int i, Object obj, nbf nbfVar) {
        cn7.c0(i).a.b(new l23(i, nbfVar, (byte) 28));
    }

    @Override // v81
    public final void f(int i, Object obj, long j, u81 u81Var) {
        dod dodVar = new dod();
        dodVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(dodVar, new lc((byte) 0), new jz4(u81Var, (byte) 21));
    }

    @Override // v81
    public final void g(int i, Object obj, Object obj2) {
        cn7.c0(i).a.b(new l23(i, (p7d) obj2, (byte) 29));
    }

    @Override // v81
    public final boolean j(Object obj) {
        return false;
    }
}
