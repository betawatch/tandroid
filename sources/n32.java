// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n32 extends m86 {
    public final /* synthetic */ u22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n32(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override // m86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        y32 y32Var = (y32) this.r.V;
        return dd8.e(56.0f, y32Var.N.getPaddingTop() - y32Var.d.W.c, k);
    }

    @Override // m86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
