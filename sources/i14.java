// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class i14 extends k34 {
    public final /* synthetic */ w34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i14(w34 w34Var, Context context) {
        super(w34Var, context, 0);
        this.I = w34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
