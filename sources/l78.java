// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l78 extends mk9 {
    public final /* synthetic */ wkb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l78(wkb wkbVar, Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, a88Var, bitmap, bitmap2, tn0Var);
        this.I = wkbVar;
    }

    @Override // mk9
    public final void g(o21 o21Var) {
        int indexOf = o21.a.indexOf(o21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        wkb wkbVar = this.I;
        wkbVar.O0.b(indexOf);
        wkbVar.s(o21Var);
    }
}
