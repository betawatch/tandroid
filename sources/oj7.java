// default package

import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oj7 extends k81 {
    public final /* synthetic */ pk7 e;

    public oj7(pk7 pk7Var) {
        this.e = pk7Var;
    }

    @Override // k81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // k81
    public final void e(int i, Object obj, vpc vpcVar) {
        this.e.getMessagesStorage().a.b(new kj7(i, (f) vpcVar, (byte) 1));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new lj7(j81Var, (byte) 1));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        en7.a0(i).a.b(new d33(i, obj2, (byte) 27));
    }

    @Override // k81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
