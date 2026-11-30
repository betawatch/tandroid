// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dv5 extends fpb {
    public final /* synthetic */ ev5 E;
    public final l04 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv5(ev5 ev5Var, Context context) {
        super(context);
        this.E = ev5Var;
        this.x = new l04(this, (byte) 16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l04 l04Var = this.x;
        hl.r(l04Var);
        if (this.y) {
            hl.e3(l04Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.x);
    }
}
