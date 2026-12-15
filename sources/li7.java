// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class li7 extends n81 {
    public final /* synthetic */ oj7 e;

    public li7(oj7 oj7Var) {
        this.e = oj7Var;
    }

    @Override // n81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // n81
    public final void e(int i, Object obj, vmc vmcVar) {
        this.e.getMessagesStorage().a.b(new hi7(i, (f) vmcVar, (byte) 1));
    }

    @Override // n81
    public final void f(int i, Object obj, long j, m81 m81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new ii7(m81Var, (byte) 1));
    }

    @Override // n81
    public final void g(int i, Object obj, Object obj2) {
        cm7.a0(i).a.b(new f33(i, obj2, (byte) 28));
    }

    @Override // n81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
