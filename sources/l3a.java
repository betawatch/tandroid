// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l3a extends EditTextBoldCursor {
    public final yl N1;
    public int O1;
    public final zn P1;
    public final /* synthetic */ nvb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3a(Context context, nvb nvbVar) {
        super(context);
        this.Q1 = nvbVar;
        this.N1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.P1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(svb.w0(this.O1 < 0 ? svb.p7 : svb.P5, this.Q1), false);
        zn znVar = this.P1;
        znVar.u(a);
        znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        znVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zn znVar = this.P1;
        if (znVar != null) {
            this.O1 = 12 - charSequence.length();
            znVar.a();
            znVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
