// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
