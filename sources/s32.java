// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s32 extends h96 {
    public final /* synthetic */ yr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(yr0 yr0Var, Context context) {
        super(context);
        this.r = yr0Var;
    }

    @Override // h96
    public final int k(int i, View view) {
        return io9.f(7.0f, ((u32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // h96
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
