// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l32 extends w66 {
    public final /* synthetic */ as0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l32(as0 as0Var, Context context) {
        super(context);
        this.r = as0Var;
    }

    @Override // w66
    public final int k(int i, View view) {
        return mk9.f(7.0f, ((n32) this.r.R).n.getPaddingTop(), super.k(i, view));
    }

    @Override // w66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
