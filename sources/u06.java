// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u06 extends ee9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ pf8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u06(pf8 pf8Var, Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, r08Var, bitmap, null, null);
        this.G = pf8Var;
        this.F = bitmap2;
    }

    @Override // ee9
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        pf8 pf8Var = this.G;
        pf8Var.j1.b(indexOf);
        pf8Var.s(w01Var);
    }
}
