// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f44 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f44(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                u54 u54Var = ((g44) obj).J;
                try {
                    zb6 zb6Var = new zb6(u54Var.T.getContext(), 0, f);
                    zb6Var.a = i;
                    u54Var.U.v0(zb6Var);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                qba qbaVar = (qba) obj;
                try {
                    zb6 zb6Var2 = new zb6(qbaVar.l0.getContext(), 0, f);
                    zb6Var2.a = i;
                    qbaVar.v0.v0(zb6Var2);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
        }
    }
}
