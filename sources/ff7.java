// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ff7 extends n71 {
    public final /* synthetic */ fg7 e;

    public ff7(fg7 fg7Var) {
        this.e = fg7Var;
    }

    @Override // n71
    public final boolean b(Object obj) {
        return true;
    }

    @Override // n71
    public final void e(int i, Object obj, lhc lhcVar) {
        this.e.getMessagesStorage().a.c(new bf7(i, (f) lhcVar, (byte) 1));
    }

    @Override // n71
    public final void f(int i, Object obj, long j, m71 m71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new cf7(m71Var, (byte) 1));
    }

    @Override // n71
    public final void g(int i, Object obj, Object obj2) {
        vi7.a0(i).a.c(new lm3(i, obj2, (byte) 26));
    }

    @Override // n71
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
