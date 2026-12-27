// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uj1 {
    public final wp7 a;
    public final ConnectionsManager b;

    public uj1(int i) {
        this.a = wp7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, ege egeVar) {
        zfd zfdVar = new zfd();
        zfdVar.peer = this.a.n1(j);
        this.b.sendRequest(zfdVar, new rj1(egeVar, (byte) 0));
    }

    public final void b(long j, goc gocVar, ege egeVar) {
        tj1 tj1Var = new tj1();
        wp7 wp7Var = this.a;
        wp7Var.C1(j);
        tj1Var.j = j;
        tj1Var.k = wp7Var.O0(Long.valueOf(-j));
        ho7 ho7Var = new ho7(tj1Var, gocVar, egeVar, (byte) 8);
        x0 x0Var = new x0(tj1Var, egeVar, (byte) 15);
        ConnectionsManager.getInstance(aee.w0).sendRequest(new sqc((byte) 25), new aq0((ege) x0Var, wp7.w1(aee.w0), (ege) ho7Var, (byte) 1));
    }
}
