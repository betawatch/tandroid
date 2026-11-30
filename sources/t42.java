// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t42 extends f76 {
    public final /* synthetic */ v22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t42(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override // f76
    public final int k(int i, View view) {
        int k = super.k(i, view);
        x42 x42Var = (x42) this.r.V;
        return k - (x42Var.M.getPaddingTop() - (x42Var.r0 - x42Var.q0));
    }

    @Override // f76
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
