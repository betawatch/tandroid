// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qg7 extends f81 {
    public final /* synthetic */ qh7 e;

    public qg7(qh7 qh7Var) {
        this.e = qh7Var;
    }

    @Override // f81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // f81
    public final void e(int i, Object obj, fkc fkcVar) {
        this.e.getMessagesStorage().a.b(new mg7(i, (f) fkcVar, (byte) 1));
    }

    @Override // f81
    public final void f(int i, Object obj, long j, e81 e81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new ng7(e81Var, (byte) 1));
    }

    @Override // f81
    public final void g(int i, Object obj, Object obj2) {
        gk7.a0(i).a.b(new kn3(i, obj2, (byte) 27));
    }

    @Override // f81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
