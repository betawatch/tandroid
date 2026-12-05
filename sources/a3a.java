// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a3a extends EditTextBoldCursor {
    public final tl N1;
    public int O1;
    public final un P1;
    public final /* synthetic */ hvb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(Context context, hvb hvbVar) {
        super(context);
        this.Q1 = hvbVar;
        this.N1 = new tl(this);
        un unVar = new un(false, true, true);
        this.P1 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(lvb.v0(this.O1 < 0 ? lvb.p7 : lvb.P5, this.Q1), false);
        un unVar = this.P1;
        unVar.u(a);
        unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.P1;
        if (unVar != null) {
            this.O1 = 12 - charSequence.length();
            unVar.a();
            unVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
