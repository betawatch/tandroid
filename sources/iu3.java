// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class iu3 extends hu3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ kqb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ ju3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu3(ju3 ju3Var, Context context, kqb kqbVar, int i, kqb kqbVar2, boolean z) {
        super(context, kqbVar);
        this.i2 = ju3Var;
        this.f2 = i;
        this.g2 = kqbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ju3 ju3Var = this.i2;
        gn gnVar = ju3Var.y;
        gnVar.u(ju3Var.w.a(pqb.v0(ju3Var.x <= 0 ? pqb.p7 : pqb.P5, this.g2), false));
        gnVar.setBounds(getScrollX(), getHeight() - Math.min(gl.M(52.0f), getHeight()), gl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        gnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sc6.M0(2131744082, null));
            hpb hpbVar = new hpb();
            hpbVar.a |= 8;
            spannableStringBuilder3.setSpan(new ipb(hpbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, sc6.M0(2131746056, null));
        }
    }

    @Override // hu3, org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ju3 ju3Var = this.i2;
        gn gnVar = ju3Var.y;
        if (gnVar == null || this.f2 <= 0) {
            return;
        }
        gnVar.a();
        ju3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
