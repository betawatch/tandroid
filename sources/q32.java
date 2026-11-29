// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q32 extends w66 {
    public final /* synthetic */ r32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override // w66
    public final int k(int i, View view) {
        return mk9.f(8.0f, ((c42) this.r.V).s.getPaddingTop() - hm.m, super.k(i, view));
    }

    @Override // w66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
