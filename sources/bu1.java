// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bu1 extends nk8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ hw1 c;

    public bu1(hw1 hw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = hw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.H((vt6) this.b.get(0), wmcVar, z, i2, z2, 0L);
    }

    @Override // nk8, uk8
    public final ys5 k(int i) {
        return new ys5(this.a, null, 0);
    }
}
