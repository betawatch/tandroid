// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p22 extends f76 {
    public final /* synthetic */ ar0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(ar0 ar0Var, Context context) {
        super(context);
        this.r = ar0Var;
    }

    @Override // f76
    public final int k(int i, View view) {
        return jl9.f(7.0f, ((r22) this.r.R).n.getPaddingTop(), super.k(i, view));
    }

    @Override // f76
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
