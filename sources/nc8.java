// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nc8 extends ar9 {
    public final /* synthetic */ rtb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc8(rtb rtbVar, Context context, cd8 cd8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context, cd8Var, bitmap, bitmap2, po0Var);
        this.I = rtbVar;
    }

    @Override // ar9
    public final void g(o31 o31Var) {
        int indexOf = o31.a.indexOf(o31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        rtb rtbVar = this.I;
        rtbVar.O0.b(indexOf);
        rtbVar.s(o31Var);
    }
}
