// default package

import android.location.Location;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o52 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t52 b;

    public /* synthetic */ o52(t52 t52Var, byte b) {
        this.a = b;
        this.b = t52Var;
    }

    @Override // uu2
    public final void accept(Object obj) {
        byte b = this.a;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                t52Var.S((p25) obj);
                break;
            default:
                t52Var.a0((Location) obj);
                break;
        }
    }
}
