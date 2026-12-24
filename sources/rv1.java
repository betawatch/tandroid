// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rv1 extends wt8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yx1 c;

    public rv1(yx1 yx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((a27) this.b.get(0), n0dVar, z, i2, z2, 0L);
    }

    @Override // wt8, cu8
    public final zz5 k(int i) {
        return new zz5(this.a, null, 0);
    }
}
