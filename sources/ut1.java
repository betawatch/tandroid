// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ut1 extends kn8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zv1 c;

    public ut1(zv1 zv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((xv6) this.b.get(0), fscVar, z, i2, z2, 0L);
    }

    @Override // kn8, qn8
    public final iu5 k(int i) {
        return new iu5(this.a, null, 0);
    }
}
