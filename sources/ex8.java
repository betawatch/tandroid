// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ex8 extends lu3 {
    public final ll f2;
    public int g2;
    public final hn h2;
    public final /* synthetic */ tx8 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex8(tx8 tx8Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.i2 = tx8Var;
        this.f2 = new ll(this);
        hn hnVar = new hn(false, true, true);
        this.h2 = hnVar;
        hnVar.n(0.2f, 160L, v43.h);
        hnVar.w(hl.M(15.33f));
        hnVar.setCallback(this);
        hnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(xrb.v0(this.g2 < 0 ? xrb.p7 : xrb.P5, this.i2.f), false);
        hn hnVar = this.h2;
        hnVar.u(a);
        hnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hn hnVar = this.h2;
        if (hnVar != null) {
            this.g2 = 12 - charSequence.length();
            hnVar.a();
            hnVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
