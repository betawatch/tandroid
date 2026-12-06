// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b24 extends k44 {
    public final /* synthetic */ w44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b24(w44 w44Var, Context context) {
        super(w44Var, context, 2);
        this.I = w44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
