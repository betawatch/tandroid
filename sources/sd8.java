// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sd8 extends fs9 {
    public final /* synthetic */ xub I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd8(xub xubVar, Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2, to0 to0Var) {
        super(context, he8Var, bitmap, bitmap2, to0Var);
        this.I = xubVar;
    }

    @Override // fs9
    public final void g(v31 v31Var) {
        int indexOf = v31.a.indexOf(v31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        xub xubVar = this.I;
        xubVar.O0.b(indexOf);
        xubVar.s(v31Var);
    }
}
