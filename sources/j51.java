// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j51 extends EditTextBoldCursor {
    public final tl N1;
    public int O1;
    public final un P1;
    public final /* synthetic */ stb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j51(Activity activity, stb stbVar) {
        super(activity);
        this.Q1 = stbVar;
        this.N1 = new tl(this);
        un unVar = new un(false, true, true);
        this.P1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.N1.a(wtb.v0(this.O1 < 0 ? wtb.p7 : wtb.P5, this.Q1), false);
        un unVar = this.P1;
        unVar.u(a);
        unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.P1;
        if (unVar != null) {
            this.O1 = 32 - charSequence.length();
            unVar.a();
            unVar.t(this.O1 > 4 ? "" : String.valueOf(this.O1), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
