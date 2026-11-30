// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m04 extends o24 {
    public final /* synthetic */ a34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m04(a34 a34Var, Context context) {
        super(a34Var, context, 0);
        this.I = a34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
