// default package

import android.location.Location;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c62 implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;

    public /* synthetic */ c62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override // tv2
    public final void accept(Object obj) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.h0((a65) obj);
                break;
            default:
                i62Var.o0((Location) obj);
                break;
        }
    }
}
