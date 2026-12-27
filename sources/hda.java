// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hda extends EditTextBoldCursor {
    public final en Q1;
    public int R1;
    public final hp S1;
    public final /* synthetic */ bqd T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hda(Context context, bqd bqdVar) {
        super(context);
        this.T1 = bqdVar;
        this.Q1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.S1 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.Q1.a(fqd.u0(this.R1 < 0 ? fqd.j7 : fqd.J5, this.T1), false);
        hp hpVar = this.S1;
        hpVar.u(a);
        hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hp hpVar = this.S1;
        if (hpVar != null) {
            this.R1 = 12 - charSequence.length();
            hpVar.a();
            hpVar.t(this.R1 > 4 ? "" : String.valueOf(this.R1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
