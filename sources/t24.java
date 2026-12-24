// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t24 extends b54 {
    public final /* synthetic */ n54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t24(n54 n54Var, Context context) {
        super(n54Var, context, 2);
        this.I = n54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
