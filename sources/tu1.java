// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tu1 extends js8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zw1 c;

    public tu1(zw1 zw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.c.K((p07) this.b.get(0), bycVar, z, i2, z2, 0L);
    }

    @Override // js8, ps8
    public final sy5 k(int i) {
        return new sy5(this.a, null, 0);
    }
}
