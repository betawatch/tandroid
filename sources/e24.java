// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
