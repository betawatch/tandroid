// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mu3 extends lu3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ trb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ nu3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu3(nu3 nu3Var, Context context, trb trbVar, int i, trb trbVar2, boolean z) {
        super(context, trbVar);
        this.i2 = nu3Var;
        this.f2 = i;
        this.g2 = trbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nu3 nu3Var = this.i2;
        hn hnVar = nu3Var.y;
        hnVar.u(nu3Var.w.a(xrb.v0(nu3Var.x <= 0 ? xrb.p7 : xrb.P5, this.g2), false));
        hnVar.setBounds(getScrollX(), getHeight() - Math.min(hl.M(52.0f), getHeight()), hl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new xbc(hl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xd6.M0(2131744082, null));
            pqb pqbVar = new pqb();
            pqbVar.a |= 8;
            spannableStringBuilder3.setSpan(new qqb(pqbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, xd6.M0(2131746056, null));
        }
    }

    @Override // lu3, org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        nu3 nu3Var = this.i2;
        hn hnVar = nu3Var.y;
        if (hnVar == null || this.f2 <= 0) {
            return;
        }
        hnVar.a();
        nu3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
