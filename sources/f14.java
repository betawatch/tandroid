// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f14 extends h34 {
    public final /* synthetic */ t34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(t34 t34Var, Context context) {
        super(t34Var, context, 0);
        this.I = t34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
