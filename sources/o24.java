// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o24 extends c54 {
    public final /* synthetic */ o54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(o54 o54Var, Context context) {
        super(o54Var, context, 1);
        this.I = o54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
