// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k42 extends w66 {
    public final /* synthetic */ r32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k42(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override // w66
    public final int k(int i, View view) {
        return mk9.f(56.0f, ((v42) this.r.V).r.getPaddingTop() - hm.m, super.k(i, view));
    }

    @Override // w66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
