// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s32 extends w86 {
    public final /* synthetic */ xr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(xr0 xr0Var, Context context) {
        super(context);
        this.r = xr0Var;
    }

    @Override // w86
    public final int k(int i, View view) {
        return dn9.f(7.0f, ((u32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // w86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
