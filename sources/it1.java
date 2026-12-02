// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class it1 extends lh8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ov1 c;

    public it1(ov1 ov1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = ov1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.H((rr6) this.b.get(0), vjcVar, z, i2, z2, 0L);
    }

    @Override // lh8, rh8
    public final lq5 k(int i) {
        return new lq5(this.a, null, 0);
    }
}
