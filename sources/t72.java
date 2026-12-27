// default package

import android.location.Location;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z72 b;

    public /* synthetic */ t72(z72 z72Var, byte b) {
        this.a = b;
        this.b = z72Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        z72 z72Var = this.b;
        switch (b) {
            case 0:
                z72Var.i0((lc5) obj);
                break;
            default:
                z72Var.p0((Location) obj);
                break;
        }
    }
}
