// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u04 extends t04 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ h8c j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ v04 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(v04 v04Var, Context context, h8c h8cVar, int i, h8c h8cVar2, boolean z) {
        super(context, h8cVar);
        this.l2 = v04Var;
        this.i2 = i;
        this.j2 = h8cVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        v04 v04Var = this.l2;
        jp jpVar = v04Var.y;
        jpVar.u(v04Var.w.a(l8c.u0(v04Var.x <= 0 ? l8c.j7 : l8c.J5, this.j2), false));
        jpVar.setBounds(getScrollX(), getHeight() - Math.min(cn.M(52.0f), getHeight()), cn.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        jpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
            spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xo6.M0(2131743883, null));
            c7c c7cVar = new c7c();
            c7cVar.a |= 8;
            spannableStringBuilder3.setSpan(new d7c(c7cVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, xo6.M0(2131745898, null));
        }
    }

    @Override // t04, org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        v04 v04Var = this.l2;
        jp jpVar = v04Var.y;
        if (jpVar == null || this.i2 <= 0) {
            return;
        }
        jpVar.a();
        v04Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
