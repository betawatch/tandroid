// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b38 extends cf9 {
    public final /* synthetic */ sdb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b38(sdb sdbVar, Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2, nn0 nn0Var) {
        super(context, q38Var, bitmap, bitmap2, nn0Var);
        this.I = sdbVar;
    }

    @Override // cf9
    public final void g(c21 c21Var) {
        int indexOf = c21.a.indexOf(c21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        sdb sdbVar = this.I;
        sdbVar.O0.b(indexOf);
        sdbVar.s(c21Var);
    }
}
