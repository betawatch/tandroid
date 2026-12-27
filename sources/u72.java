// default package

import android.location.Location;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u72 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a82 b;

    public /* synthetic */ u72(a82 a82Var, byte b) {
        this.a = b;
        this.b = a82Var;
    }

    @Override // gy2
    public final void accept(Object obj) {
        byte b = this.a;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                a82Var.i0((mc5) obj);
                break;
            default:
                a82Var.p0((Location) obj);
                break;
        }
    }
}
