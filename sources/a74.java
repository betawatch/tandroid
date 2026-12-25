// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a74 extends b94 {
    public final /* synthetic */ n94 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a74(n94 n94Var, Context context) {
        super(n94Var, context, 0);
        this.L = n94Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
