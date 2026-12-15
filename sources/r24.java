// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r24 extends a54 {
    public final /* synthetic */ m54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r24(m54 m54Var, Context context) {
        super(m54Var, context, 2);
        this.I = m54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
