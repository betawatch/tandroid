// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h09 extends bw3 {
    public final tl f2;
    public int g2;
    public final un h2;
    public final /* synthetic */ w09 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h09(w09 w09Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.i2 = w09Var;
        this.f2 = new tl(this);
        un unVar = new un(false, true, true);
        this.h2 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(lvb.v0(this.g2 < 0 ? lvb.p7 : lvb.P5, this.i2.f), false);
        un unVar = this.h2;
        unVar.u(a);
        unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.h2;
        if (unVar != null) {
            this.g2 = 12 - charSequence.length();
            unVar.a();
            unVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
