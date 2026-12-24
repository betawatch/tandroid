// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class g78 extends ml9 {
    public final /* synthetic */ bnb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g78(bnb bnbVar, Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2, an0 an0Var) {
        super(context, v78Var, bitmap, bitmap2, an0Var);
        this.F = bnbVar;
    }

    @Override // ml9
    public final void g(b21 b21Var) {
        int indexOf = b21.a.indexOf(b21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        bnb bnbVar = this.F;
        bnbVar.L0.b(indexOf);
        bnbVar.s(b21Var);
    }
}
