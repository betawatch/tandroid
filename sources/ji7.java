// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ji7 extends n81 {
    public final /* synthetic */ mj7 e;

    public ji7(mj7 mj7Var) {
        this.e = mj7Var;
    }

    @Override // n81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // n81
    public final void e(int i, Object obj, smc smcVar) {
        this.e.getMessagesStorage().a.b(new fi7(i, (f) smcVar, (byte) 1));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new gi7(m81Var, (byte) 1));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        am7.a0(i).a.b(new f33(i, obj2, (byte) 28));
    }

    @Override // n81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
