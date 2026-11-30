// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b08 extends ee9 {
    public final /* synthetic */ ueb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b08(ueb uebVar, Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context, r08Var, bitmap, bitmap2, tl0Var);
        this.F = uebVar;
    }

    @Override // ee9
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ueb uebVar = this.F;
        uebVar.a1.b(indexOf);
        uebVar.s(w01Var);
    }
}
