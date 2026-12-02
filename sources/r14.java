// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r14 extends f44 {
    public final /* synthetic */ r44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r14(r44 r44Var, Context context) {
        super(r44Var, context, 1);
        this.I = r44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
