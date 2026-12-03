// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r42 extends w86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r42(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // w86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c52 c52Var = (c52) this.r.V;
        return dn9.f(56.0f, c52Var.K.getPaddingTop() - c52Var.d.T.c, k);
    }

    @Override // w86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
