// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ut1 extends if8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zv1 c;

    public ut1(zv1 zv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((lq6) this.b.get(0), qhcVar, z, i2, z2, 0L);
    }

    @Override // if8, of8
    public final hp5 k(int i) {
        return new hp5(this.a, null, 0);
    }
}
