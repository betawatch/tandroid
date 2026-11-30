// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uy7 extends xc9 {
    public final /* synthetic */ ndb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy7(ndb ndbVar, Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context, kz7Var, bitmap, bitmap2, tl0Var);
        this.F = ndbVar;
    }

    @Override // xc9
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ndb ndbVar = this.F;
        ndbVar.U0.b(indexOf);
        ndbVar.s(w01Var);
    }
}
