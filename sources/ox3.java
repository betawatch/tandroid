// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ox3 extends nx3 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ wie j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ px3 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox3(px3 px3Var, Context context, wie wieVar, int i, wie wieVar2, boolean z) {
        super(context, wieVar);
        this.l2 = px3Var;
        this.i2 = i;
        this.j2 = wieVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        px3 px3Var = this.l2;
        uo uoVar = px3Var.y;
        uoVar.u(px3Var.w.a(aje.u0(px3Var.x <= 0 ? aje.j7 : aje.J5, this.j2), false));
        uoVar.setBounds(getScrollX(), getHeight() - Math.min(nm.M(52.0f), getHeight()), nm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        uoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new a3f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743886, null));
            she sheVar = new she();
            sheVar.a |= 8;
            spannableStringBuilder3.setSpan(new the(sheVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ki6.M0(2131745901, null));
        }
    }

    @Override // nx3, org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        px3 px3Var = this.l2;
        uo uoVar = px3Var.y;
        if (uoVar == null || this.i2 <= 0) {
            return;
        }
        uoVar.a();
        px3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
