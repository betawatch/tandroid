// default package

import android.location.Location;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c62 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;

    public /* synthetic */ c62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.i0((q65) obj);
                break;
            default:
                i62Var.p0((Location) obj);
                break;
        }
    }
}
