// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kg7 extends a81 {
    public final /* synthetic */ kh7 e;

    public kg7(kh7 kh7Var) {
        this.e = kh7Var;
    }

    @Override // a81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // a81
    public final void e(int i, Object obj, yjc yjcVar) {
        this.e.getMessagesStorage().a.b(new gg7(i, (f) yjcVar, (byte) 1));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new hg7(z71Var, (byte) 1));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        ak7.a0(i).a.b(new en3(i, obj2, (byte) 27));
    }

    @Override // a81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
