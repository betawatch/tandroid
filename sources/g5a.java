// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g5a extends EditTextBoldCursor {
    public final fm N1;
    public int O1;
    public final io P1;
    public final /* synthetic */ ayb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5a(Context context, ayb aybVar) {
        super(context);
        this.Q1 = aybVar;
        this.N1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.P1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(eyb.u0(this.O1 < 0 ? eyb.j7 : eyb.J5, this.Q1), false);
        io ioVar = this.P1;
        ioVar.u(a);
        ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, cx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.P1;
        if (ioVar != null) {
            this.O1 = 12 - charSequence.length();
            ioVar.a();
            ioVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
