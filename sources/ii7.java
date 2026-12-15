// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ii7 extends n81 {
    public final /* synthetic */ lj7 e;

    public ii7(lj7 lj7Var) {
        this.e = lj7Var;
    }

    @Override // n81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // n81
    public final void e(int i, Object obj, qmc qmcVar) {
        this.e.getMessagesStorage().a.b(new ei7(i, (f) qmcVar, (byte) 1));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new fi7(m81Var, (byte) 1));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        zl7.a0(i).a.b(new f33(i, obj2, (byte) 28));
    }

    @Override // n81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
