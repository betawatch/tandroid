// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fw1 extends k21 {
    public final /* synthetic */ bf2 d;
    public final /* synthetic */ jw1 e;

    public fw1(jw1 jw1Var, bf2 bf2Var) {
        this.e = jw1Var;
        this.d = bf2Var;
    }

    @Override // k21
    public final void c(boolean z) {
        if (z) {
            return;
        }
        cm.g3(new er1(this.e.a, (byte) 8), 250L);
    }

    @Override // k21
    public final void d() {
        zw1 zw1Var = this.e.a;
        bf2 bf2Var = this.d;
        zw1Var.Bc = bf2Var.getMessageObject().f1();
        zw1Var.Cc = 2;
        zw1Var.Dc = null;
        bf2Var.invalidate();
    }
}
