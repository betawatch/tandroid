// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pb6 extends fr9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ fs8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(fs8 fs8Var, Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, hd8Var, bitmap, null, null);
        this.J = fs8Var;
        this.I = bitmap2;
    }

    @Override // fr9
    public final void g(t31 t31Var) {
        int indexOf = t31.a.indexOf(t31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        fs8 fs8Var = this.J;
        fs8Var.X0.b(indexOf);
        fs8Var.s(t31Var);
    }
}
