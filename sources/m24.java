// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m24 extends o44 {
    public final /* synthetic */ a54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(a54 a54Var, Context context) {
        super(a54Var, context, 0);
        this.I = a54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
