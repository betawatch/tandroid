// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f18 extends if9 {
    public final /* synthetic */ yfb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f18(yfb yfbVar, Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context, v18Var, bitmap, bitmap2, em0Var);
        this.F = yfbVar;
    }

    @Override // if9
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        yfb yfbVar = this.F;
        yfbVar.a1.b(indexOf);
        yfbVar.s(h11Var);
    }
}
