// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gz7 extends hd9 {
    public final /* synthetic */ wdb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz7(wdb wdbVar, Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2, tm0 tm0Var) {
        super(context, wz7Var, bitmap, bitmap2, tm0Var);
        this.F = wdbVar;
    }

    @Override // hd9
    public final void g(v11 v11Var) {
        int indexOf = v11.a.indexOf(v11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        wdb wdbVar = this.F;
        wdbVar.a1.b(indexOf);
        wdbVar.s(v11Var);
    }
}
