// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p04 extends o04 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ krd j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ q04 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p04(q04 q04Var, Context context, krd krdVar, int i, krd krdVar2, boolean z) {
        super(context, krdVar);
        this.l2 = q04Var;
        this.i2 = i;
        this.j2 = krdVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        q04 q04Var = this.l2;
        hp hpVar = q04Var.y;
        hpVar.u(q04Var.w.a(ord.u0(q04Var.x <= 0 ? ord.j7 : ord.J5, this.j2), false));
        hpVar.setBounds(getScrollX(), getHeight() - Math.min(an.M(52.0f), getHeight()), an.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new ice(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qo6.M0(2131743886, null));
            gqd gqdVar = new gqd();
            gqdVar.a |= 8;
            spannableStringBuilder3.setSpan(new hqd(gqdVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, qo6.M0(2131745901, null));
        }
    }

    @Override // o04, org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        q04 q04Var = this.l2;
        hp hpVar = q04Var.y;
        if (hpVar == null || this.i2 <= 0) {
            return;
        }
        hpVar.a();
        q04Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
