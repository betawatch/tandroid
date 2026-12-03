// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class s14 extends g44 {
    public final /* synthetic */ s44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(s44 s44Var, Context context) {
        super(s44Var, context, 1);
        this.I = s44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
