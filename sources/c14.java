// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c14 extends l34 {
    public final /* synthetic */ x34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(x34 x34Var, Context context) {
        super(x34Var, context, 2);
        this.I = x34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
