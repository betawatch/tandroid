// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b14 extends k34 {
    public final /* synthetic */ w34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(w34 w34Var, Context context) {
        super(w34Var, context, 2);
        this.I = w34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
