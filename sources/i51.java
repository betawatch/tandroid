// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i51 extends EditTextBoldCursor {
    public final sl N1;
    public int O1;
    public final tn P1;
    public final /* synthetic */ rtb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i51(Activity activity, rtb rtbVar) {
        super(activity);
        this.Q1 = rtbVar;
        this.N1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.P1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(wtb.v0(this.O1 < 0 ? wtb.p7 : wtb.P5, this.Q1), false);
        tn tnVar = this.P1;
        tnVar.u(a);
        tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        tnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.P1;
        if (tnVar != null) {
            this.O1 = 32 - charSequence.length();
            tnVar.a();
            tnVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
