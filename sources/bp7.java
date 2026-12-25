// default package

import org.telegram.tlgen.TLMethod_messages_getAvailableEffects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bp7 extends da1 {
    public final /* synthetic */ cq7 e;

    public bp7(cq7 cq7Var) {
        this.e = cq7Var;
    }

    @Override // da1
    public final boolean b(Object obj) {
        return true;
    }

    @Override // da1
    public final void e(int i, Object obj, vwc vwcVar) {
        this.e.getMessagesStorage().a.b(new xo7(i, (e) vwcVar, (byte) 1));
    }

    @Override // da1
    public final void f(int i, Object obj, long j, ca1 ca1Var) {
        TLMethod_messages_getAvailableEffects tLMethod_messages_getAvailableEffects = new TLMethod_messages_getAvailableEffects();
        tLMethod_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_messages_getAvailableEffects, new yo7(ca1Var, (byte) 1));
    }

    @Override // da1
    public final void g(int i, Object obj, Object obj2) {
        qs7.a0(i).a.b(new l53(i, obj2, (byte) 27));
    }

    @Override // da1
    public final void h(int i, long j) {
        this.e.d4.edit().putLong("effects_last_" + i, j).apply();
    }
}
