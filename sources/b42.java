// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b42 extends sa6 {
    public final /* synthetic */ is0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b42(is0 is0Var, Context context) {
        super(context);
        this.r = is0Var;
    }

    @Override // sa6
    public final int k(int i, View view) {
        return op9.f(7.0f, ((d42) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // sa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
