// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n56 extends mk9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ jm8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n56(jm8 jm8Var, Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, a88Var, bitmap, null, null);
        this.J = jm8Var;
        this.I = bitmap2;
    }

    @Override // mk9
    public final void g(o21 o21Var) {
        int indexOf = o21.a.indexOf(o21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        jm8 jm8Var = this.J;
        jm8Var.X0.b(indexOf);
        jm8Var.s(o21Var);
    }
}
