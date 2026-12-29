// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h6a extends EditTextBoldCursor {
    public final rm Q1;
    public int R1;
    public final uo S1;
    public final /* synthetic */ ule T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6a(Context context, ule uleVar) {
        super(context);
        this.T1 = uleVar;
        this.Q1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.S1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.Q1.a(yle.u0(this.R1 < 0 ? yle.j7 : yle.J5, this.T1), false);
        uo uoVar = this.S1;
        uoVar.u(a);
        uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        uoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.S1;
        if (uoVar != null) {
            this.R1 = 12 - charSequence.length();
            uoVar.a();
            uoVar.t(this.R1 > 4 ? "" : String.valueOf(this.R1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
