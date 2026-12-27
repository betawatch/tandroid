// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jv1 extends ss8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ qx1 c;

    public jv1(qx1 qx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = qx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        this.c.K((f17) this.b.get(0), dieVar, z, i2, z2, 0L);
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        return new oz5(this.a, null, 0);
    }
}
