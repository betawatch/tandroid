// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class dmb extends jp5 {
    public final /* synthetic */ lmb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmb(lmb lmbVar, Context context) {
        super(context);
        this.a = lmbVar;
    }

    @Override // jp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        d50 d50Var = this.a.J0;
        if (d50Var != null) {
            d50Var.m();
        }
    }
}
