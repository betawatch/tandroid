// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b7f extends y5f {
    public final wie f0;
    public vo2 g0;
    public boolean h0;

    public b7f(Context context, wie wieVar) {
        super(6, 0, wieVar, context, false, false);
        this.f0 = wieVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-nm.O(0.33f));
        this.c.setTranslationY(-nm.O(0.67f));
    }

    @Override // y5f
    public final void i(int i) {
        vo2 vo2Var;
        super.i(i);
        if (!this.h0 || (vo2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(vo2Var);
    }
}
