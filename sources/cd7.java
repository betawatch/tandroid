// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cd7 extends c71 {
    public final /* synthetic */ ce7 e;

    public cd7(ce7 ce7Var) {
        this.e = ce7Var;
    }

    @Override // c71
    public final boolean b(Object obj) {
        return true;
    }

    @Override // c71
    public final void e(int i, Object obj, zec zecVar) {
        this.e.getMessagesStorage().a.c(new yc7(i, (f) zecVar, (byte) 1));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new zc7(b71Var, (byte) 1));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        rg7.a0(i).a.c(new rl3(i, obj2, (byte) 26));
    }

    @Override // c71
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
