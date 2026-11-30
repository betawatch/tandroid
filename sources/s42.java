// default package

import android.location.Location;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s42 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ s42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.S((u15) obj);
                break;
            default:
                x42Var.Z((Location) obj);
                break;
        }
    }
}
