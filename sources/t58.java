// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t58 extends ui9 {
    public final /* synthetic */ bjb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t58(bjb bjbVar, Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, i68Var, bitmap, bitmap2, tn0Var);
        this.I = bjbVar;
    }

    @Override // ui9
    public final void g(n21 n21Var) {
        int indexOf = n21.a.indexOf(n21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        bjb bjbVar = this.I;
        bjbVar.O0.b(indexOf);
        bjbVar.s(n21Var);
    }
}
