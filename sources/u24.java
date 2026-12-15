// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u24 extends d54 {
    public final /* synthetic */ p54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(p54 p54Var, Context context) {
        super(p54Var, context, 2);
        this.I = p54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
