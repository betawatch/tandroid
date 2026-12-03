// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ag7 extends a81 {
    public final /* synthetic */ ah7 e;

    public ag7(ah7 ah7Var) {
        this.e = ah7Var;
    }

    @Override // a81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // a81
    public final void e(int i, Object obj, jic jicVar) {
        this.e.getMessagesStorage().a.b(new wf7(i, (f) jicVar, (byte) 1));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new xf7(z71Var, (byte) 1));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.b(new fn3(i, obj2, (byte) 27));
    }

    @Override // a81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
