// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e24 extends g44 {
    public final /* synthetic */ s44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(s44 s44Var, Context context) {
        super(s44Var, context, 0);
        this.I = s44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
