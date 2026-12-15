// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bu1 extends ol8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ gw1 c;

    public bu1(gw1 gw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((qu6) this.b.get(0), qocVar, z, i2, z2, 0L);
    }

    @Override // ol8, ul8
    public final tt5 k(int i) {
        return new tt5(this.a, null, 0);
    }
}
