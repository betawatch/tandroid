// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sl1 extends v61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl1(f89 f89Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = f89Var;
    }

    @Override // v61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((bf2) obj).t2();
                break;
            case 1:
                ((bf2) obj).t2();
                break;
            default:
                ((f89) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sl1(bf2 bf2Var, bf2 bf2Var2, byte b) {
        super(bf2Var);
        this.k = b;
        this.l = bf2Var2;
    }
}
