// default package

import android.location.Location;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e72 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;

    public /* synthetic */ e72(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override // lx2
    public final void accept(Object obj) {
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                k72Var.h0((jb5) obj);
                break;
            default:
                k72Var.o0((Location) obj);
                break;
        }
    }
}
