// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class r16 extends jf9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ ug8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r16(ug8 ug8Var, Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, w18Var, bitmap, null, null);
        this.G = ug8Var;
        this.F = bitmap2;
    }

    @Override // jf9
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ug8 ug8Var = this.G;
        ug8Var.j1.b(indexOf);
        ug8Var.s(h11Var);
    }
}
