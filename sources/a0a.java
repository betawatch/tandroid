// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a0a extends EditTextBoldCursor {
    public final ll N1;
    public int O1;
    public final hn P1;
    public final /* synthetic */ trb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0a(Context context, trb trbVar) {
        super(context);
        this.Q1 = trbVar;
        this.N1 = new ll(this);
        hn hnVar = new hn(false, true, true);
        this.P1 = hnVar;
        hnVar.n(0.2f, 160L, v43.h);
        hnVar.w(hl.M(15.33f));
        hnVar.setCallback(this);
        hnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(xrb.v0(this.O1 < 0 ? xrb.p7 : xrb.P5, this.Q1), false);
        hn hnVar = this.P1;
        hnVar.u(a);
        hnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hn hnVar = this.P1;
        if (hnVar != null) {
            this.O1 = 12 - charSequence.length();
            hnVar.a();
            hnVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
