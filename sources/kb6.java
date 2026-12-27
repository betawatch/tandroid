// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kb6 extends zr9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ bt8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb6(bt8 bt8Var, Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, ce8Var, bitmap, null, null);
        this.J = bt8Var;
        this.I = bitmap2;
    }

    @Override // zr9
    public final void g(p31 p31Var) {
        int indexOf = p31.a.indexOf(p31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        bt8 bt8Var = this.J;
        bt8Var.X0.b(indexOf);
        bt8Var.s(p31Var);
    }
}
