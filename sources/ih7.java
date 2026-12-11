// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ih7 extends k81 {
    public final /* synthetic */ li7 e;

    public ih7(li7 li7Var) {
        this.e = li7Var;
    }

    @Override // k81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // k81
    public final void e(int i, Object obj, qkc qkcVar) {
        this.e.getMessagesStorage().a.b(new eh7(i, (f) qkcVar, (byte) 1));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new fh7(j81Var, (byte) 1));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        zk7.a0(i).a.b(new t23(i, obj2, (byte) 28));
    }

    @Override // k81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
