// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rz5 extends xc9 {
    public final /* synthetic */ Bitmap F;
    public final /* synthetic */ he8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz5(he8 he8Var, Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, kz7Var, bitmap, null, null);
        this.G = he8Var;
        this.F = bitmap2;
    }

    @Override // xc9
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        he8 he8Var = this.G;
        he8Var.d1.b(indexOf);
        he8Var.s(w01Var);
    }
}
