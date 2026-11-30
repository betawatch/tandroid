// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f04 extends o24 {
    public final /* synthetic */ a34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(a34 a34Var, Context context) {
        super(a34Var, context, 2);
        this.I = a34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
