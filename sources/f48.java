// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f48 extends ji9 {
    public final /* synthetic */ fjb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f48(fjb fjbVar, Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, x48Var, bitmap, bitmap2, cn0Var);
        this.F = fjbVar;
    }

    @Override // ji9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        fjb fjbVar = this.F;
        fjbVar.K0.b(indexOf);
        fjbVar.s(e21Var);
    }
}
