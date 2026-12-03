// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m26 extends zf9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ kh8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m26(kh8 kh8Var, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, m28Var, bitmap, null, null);
        this.G = kh8Var;
        this.F = bitmap2;
    }

    @Override // zf9
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        kh8 kh8Var = this.G;
        kh8Var.n1.b(indexOf);
        kh8Var.s(t11Var);
    }
}
