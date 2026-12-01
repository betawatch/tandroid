// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f32 extends b86 {
    public final /* synthetic */ lr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f32(lr0 lr0Var, Context context) {
        super(context);
        this.r = lr0Var;
    }

    @Override // b86
    public final int k(int i, View view) {
        return nm9.f(7.0f, ((h32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // b86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
