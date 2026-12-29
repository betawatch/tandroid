// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r32 extends yb6 {
    public final /* synthetic */ s32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(s32 s32Var, Context context) {
        super(context);
        this.r = s32Var;
    }

    @Override // yb6
    public final int k(int i, View view) {
        return y69.f(7.0f, ((u32) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // yb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
