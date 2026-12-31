// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c26 extends cf9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ oh8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c26(oh8 oh8Var, Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, q38Var, bitmap, null, null);
        this.J = oh8Var;
        this.I = bitmap2;
    }

    @Override // cf9
    public final void g(c21 c21Var) {
        int indexOf = c21.a.indexOf(c21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        oh8 oh8Var = this.J;
        oh8Var.X0.b(indexOf);
        oh8Var.s(c21Var);
    }
}
