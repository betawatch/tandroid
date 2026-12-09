// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eu1 extends xk8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ kw1 c;

    public eu1(kw1 kw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = kw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((hu6) this.b.get(0), gncVar, z, i2, z2, 0L);
    }

    @Override // xk8, dl8
    public final zs5 k(int i) {
        return new zs5(this.a, null, 0);
    }
}
