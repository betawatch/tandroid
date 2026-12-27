// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p56 extends ond {
    public final /* synthetic */ q56 H;
    public final t04 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p56(q56 q56Var, Context context) {
        super(context);
        this.H = q56Var;
        this.x = new t04(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t04 t04Var = this.x;
        an.r(t04Var);
        if (this.y) {
            an.i3(t04Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.x);
    }
}
