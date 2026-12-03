// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d24 extends f44 {
    public final /* synthetic */ r44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d24(r44 r44Var, Context context) {
        super(r44Var, context, 0);
        this.I = r44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
