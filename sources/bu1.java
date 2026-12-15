// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bu1 extends ul8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ gw1 c;

    public bu1(gw1 gw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((wu6) this.b.get(0), bpcVar, z, i2, z2, 0L);
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        return new yt5(this.a, null, 0);
    }
}
