// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t51 extends EditTextBoldCursor {
    public final fm N1;
    public int O1;
    public final ho P1;
    public final /* synthetic */ iwb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t51(Activity activity, iwb iwbVar) {
        super(activity);
        this.Q1 = iwbVar;
        this.N1 = new fm(this);
        ho hoVar = new ho(false, true, true);
        this.P1 = hoVar;
        hoVar.n(0.2f, 160L, t63.h);
        hoVar.w(bm.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(nwb.w0(this.O1 < 0 ? nwb.p7 : nwb.P5, this.Q1), false);
        ho hoVar = this.P1;
        hoVar.u(a);
        hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ow3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ho hoVar = this.P1;
        if (hoVar != null) {
            this.O1 = 32 - charSequence.length();
            hoVar.a();
            hoVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
