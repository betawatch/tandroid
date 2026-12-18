// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class co7 extends e91 {
    public final /* synthetic */ ep7 e;

    public co7(ep7 ep7Var) {
        this.e = ep7Var;
    }

    @Override // e91
    public final boolean b(Object obj) {
        return true;
    }

    @Override // e91
    public final void e(int i, Object obj, rvc rvcVar) {
        this.e.getMessagesStorage().a.b(new yn7(i, (e) rvcVar, (byte) 1));
    }

    @Override // e91
    public final void f(int i, Object obj, long j, d91 d91Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new zn7(d91Var, (byte) 1));
    }

    @Override // e91
    public final void g(int i, Object obj, Object obj2) {
        sr7.a0(i).a.b(new k43(i, obj2, (byte) 28));
    }

    @Override // e91
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
