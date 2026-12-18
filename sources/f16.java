// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i16 b;

    public /* synthetic */ f16(i16 i16Var, byte b) {
        this.a = b;
        this.b = i16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i16 i16Var = this.b;
        switch (b) {
            case 0:
                v21 v21Var = i16Var.A;
                if (v21Var != null) {
                    i16Var.a.g(v21Var);
                    i16Var.A = null;
                    break;
                }
                break;
            default:
                i16Var.a(null, true, null);
                break;
        }
    }
}
