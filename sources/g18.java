// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
