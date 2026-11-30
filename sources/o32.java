// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o32 extends b66 {
    public final /* synthetic */ v22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o32(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override // b66
    public final int k(int i, View view) {
        return ck9.f(56.0f, ((z32) this.r.V).r.getPaddingTop() - gl.m, super.k(i, view));
    }

    @Override // b66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
