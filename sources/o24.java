// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o24 extends b54 {
    public final /* synthetic */ n54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(n54 n54Var, Context context) {
        super(n54Var, context, 1);
        this.I = n54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
