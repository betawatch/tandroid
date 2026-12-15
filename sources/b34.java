// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b34 extends d54 {
    public final /* synthetic */ p54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b34(p54 p54Var, Context context) {
        super(p54Var, context, 0);
        this.I = p54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
