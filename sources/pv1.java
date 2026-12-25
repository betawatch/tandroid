// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pv1 extends ws8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wx1 c;

    public pv1(wx1 wx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = wx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((l17) this.b.get(0), bzcVar, z, i2, z2, 0L);
    }

    @Override // ws8, ct8
    public final vz5 k(int i) {
        return new vz5(this.a, null, 0);
    }
}
