// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q32 extends dc6 {
    public final /* synthetic */ r32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override // dc6
    public final int k(int i, View view) {
        return nu9.f(7.0f, ((t32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // dc6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
