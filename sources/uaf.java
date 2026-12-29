// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uaf extends q9f {
    public final ule f0;
    public wo2 g0;
    public boolean h0;

    public uaf(Context context, ule uleVar) {
        super(6, 0, uleVar, context, false, false);
        this.f0 = uleVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-nm.O(0.33f));
        this.c.setTranslationY(-nm.O(0.67f));
    }

    @Override // q9f
    public final void i(int i) {
        wo2 wo2Var;
        super.i(i);
        if (!this.h0 || (wo2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(wo2Var);
    }
}
