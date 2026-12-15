// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fi7 extends n81 {
    public final /* synthetic */ ij7 e;

    public fi7(ij7 ij7Var) {
        this.e = ij7Var;
    }

    @Override // n81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // n81
    public final void e(int i, Object obj, jmc jmcVar) {
        this.e.getMessagesStorage().a.b(new bi7(i, (f) jmcVar, (byte) 1));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new ci7(m81Var, (byte) 1));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        wl7.a0(i).a.b(new f33(i, obj2, (byte) 28));
    }

    @Override // n81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
