// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b06 extends fje {
    public final /* synthetic */ c06 H;
    public final ru3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b06(c06 c06Var, Context context) {
        super(context);
        this.H = c06Var;
        this.x = new ru3(this, (byte) 21);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru3 ru3Var = this.x;
        nm.r(ru3Var);
        if (this.y) {
            nm.i3(ru3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.x);
    }
}
