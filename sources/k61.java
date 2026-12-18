// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k61 extends EditTextBoldCursor {
    public final gm Q1;
    public int R1;
    public final jo S1;
    public final /* synthetic */ f6c T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(Activity activity, f6c f6cVar) {
        super(activity);
        this.T1 = f6cVar;
        this.Q1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.S1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.Q1.a(j6c.u0(this.R1 < 0 ? j6c.j7 : j6c.J5, this.T1), false);
        jo joVar = this.S1;
        joVar.u(a);
        joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        joVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jo joVar = this.S1;
        if (joVar != null) {
            this.R1 = 32 - charSequence.length();
            joVar.a();
            joVar.t(this.R1 > 4 ? "" : String.valueOf(this.R1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
