// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qs1 extends kf8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ku1 c;

    public qs1(ku1 ku1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = ku1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((vp6) this.b.get(0), bmfVar, z, i2, z2, 0L);
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        return new xo5(this.a, null, 0);
    }
}
