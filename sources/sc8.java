// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sc8 extends fr9 {
    public final /* synthetic */ ytb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc8(ytb ytbVar, Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2, so0 so0Var) {
        super(context, hd8Var, bitmap, bitmap2, so0Var);
        this.I = ytbVar;
    }

    @Override // fr9
    public final void g(t31 t31Var) {
        int indexOf = t31.a.indexOf(t31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ytb ytbVar = this.I;
        ytbVar.O0.b(indexOf);
        ytbVar.s(t31Var);
    }
}
