// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kv1 extends st8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ rx1 c;

    public kv1(rx1 rx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = rx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        this.c.K((t17) this.b.get(0), sjeVar, z, i2, z2, 0L);
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        return new qz5(this.a, null, 0);
    }
}
