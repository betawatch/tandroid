// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi8 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj8 b;

    public /* synthetic */ oi8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                jt1 jt1Var = qj8Var.M;
                if (jt1Var != null) {
                    jt1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                qj8Var.r = false;
                qj8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    qj8Var.I0();
                    qj8Var.finishFragment();
                    qj8Var.Q0();
                    break;
                }
                break;
        }
    }
}
