// default package

import android.location.Location;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a62 b;

    public /* synthetic */ u52(a62 a62Var, byte b) {
        this.a = b;
        this.b = a62Var;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                a62Var.i0((j85) obj);
                break;
            default:
                a62Var.p0((Location) obj);
                break;
        }
    }
}
