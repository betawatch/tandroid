// default package

import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class op7 extends fa1 {
    public final /* synthetic */ pq7 e;

    public op7(pq7 pq7Var) {
        this.e = pq7Var;
    }

    @Override // fa1
    public final boolean b(Object obj) {
        return true;
    }

    @Override // fa1
    public final void e(int i, Object obj, dyc dycVar) {
        this.e.getMessagesStorage().a.b(new kp7(i, (e) dycVar, (byte) 1));
    }

    @Override // fa1
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new lp7(ea1Var, (byte) 1));
    }

    @Override // fa1
    public final void g(int i, Object obj, Object obj2) {
        et7.a0(i).a.b(new n53(i, obj2, (byte) 27));
    }

    @Override // fa1
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
