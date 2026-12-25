// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i71 extends EditTextBoldCursor {
    public final gn Q1;
    public int R1;
    public final jp S1;
    public final /* synthetic */ z6c T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i71(Activity activity, z6c z6cVar) {
        super(activity);
        this.T1 = z6cVar;
        this.Q1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.S1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.Q1.a(d7c.u0(this.R1 < 0 ? d7c.j7 : d7c.J5, this.T1), false);
        jp jpVar = this.S1;
        jpVar.u(a);
        jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        jpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jp jpVar = this.S1;
        if (jpVar != null) {
            this.R1 = 32 - charSequence.length();
            jpVar.a();
            jpVar.t(this.R1 > 4 ? "" : String.valueOf(this.R1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
