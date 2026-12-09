// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a52 extends sa6 {
    public final /* synthetic */ h42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(h42 h42Var, Context context) {
        super(context);
        this.r = h42Var;
    }

    @Override // sa6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l52 l52Var = (l52) this.r.V;
        return op9.f(56.0f, l52Var.K.getPaddingTop() - l52Var.d.T.c, k);
    }

    @Override // sa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
