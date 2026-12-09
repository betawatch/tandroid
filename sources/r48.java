// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r48 extends si9 {
    public final /* synthetic */ kjb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r48(kjb kjbVar, Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2, bn0 bn0Var) {
        super(context, i58Var, bitmap, bitmap2, bn0Var);
        this.F = kjbVar;
    }

    @Override // si9
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        kjb kjbVar = this.F;
        kjbVar.K0.b(indexOf);
        kjbVar.s(e21Var);
    }
}
