// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d38 extends eh9 {
    public final /* synthetic */ fib F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d38(fib fibVar, Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context, u38Var, bitmap, bitmap2, rm0Var);
        this.F = fibVar;
    }

    @Override // eh9
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        fib fibVar = this.F;
        fibVar.e1.b(indexOf);
        fibVar.s(u11Var);
    }
}
