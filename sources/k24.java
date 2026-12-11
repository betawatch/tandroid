// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k24 extends m44 {
    public final /* synthetic */ y44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(y44 y44Var, Context context) {
        super(y44Var, context, 0);
        this.I = y44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
