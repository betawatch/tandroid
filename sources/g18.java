// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g18 extends jf9 {
    public final /* synthetic */ zfb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g18(zfb zfbVar, Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context, w18Var, bitmap, bitmap2, em0Var);
        this.F = zfbVar;
    }

    @Override // jf9
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        zfb zfbVar = this.F;
        zfbVar.a1.b(indexOf);
        zfbVar.s(h11Var);
    }
}
