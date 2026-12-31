// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n22 extends m86 {
    public final /* synthetic */ o22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n22(o22 o22Var, Context context) {
        super(context);
        this.r = o22Var;
    }

    @Override // m86
    public final int k(int i, View view) {
        return dd8.e(7.0f, ((q22) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // m86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
