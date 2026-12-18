// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u31 extends ls4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ u31(byte b) {
        this.a = b;
    }

    @Override // ls4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a41) obj).inOutOffset;
            case 1:
                return ((kv6) obj).R;
            default:
                return ((kv6) obj).Q;
        }
    }

    @Override // ls4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((a41) obj).setInOutOffset(f);
                break;
            case 1:
                kv6 kv6Var = (kv6) obj;
                kv6Var.R = f;
                kv6Var.invalidate();
                break;
            default:
                kv6 kv6Var2 = (kv6) obj;
                kv6Var2.Q = f;
                kv6Var2.invalidate();
                break;
        }
    }
}
