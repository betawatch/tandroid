// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f32 extends c86 {
    public final /* synthetic */ lr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f32(lr0 lr0Var, Context context) {
        super(context);
        this.r = lr0Var;
    }

    @Override // c86
    public final int k(int i, View view) {
        return mm9.f(7.0f, ((h32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // c86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
