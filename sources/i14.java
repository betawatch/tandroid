// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
