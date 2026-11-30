// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ee7 extends c71 {
    public final /* synthetic */ ef7 e;

    public ee7(ef7 ef7Var) {
        this.e = ef7Var;
    }

    @Override // c71
    public final boolean b(Object obj) {
        return true;
    }

    @Override // c71
    public final void e(int i, Object obj, ggc ggcVar) {
        this.e.getMessagesStorage().a.c(new ae7(i, (f) ggcVar, (byte) 1));
    }

    @Override // c71
    public final void f(int i, Object obj, long j, b71 b71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new be7(b71Var, (byte) 1));
    }

    @Override // c71
    public final void g(int i, Object obj, Object obj2) {
        uh7.a0(i).a.c(new tl3(i, obj2, (byte) 26));
    }

    @Override // c71
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
