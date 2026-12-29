// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class px3 extends ox3 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ ule j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ qx3 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px3(qx3 qx3Var, Context context, ule uleVar, int i, ule uleVar2, boolean z) {
        super(context, uleVar);
        this.l2 = qx3Var;
        this.i2 = i;
        this.j2 = uleVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qx3 qx3Var = this.l2;
        uo uoVar = qx3Var.y;
        uoVar.u(qx3Var.w.a(yle.u0(qx3Var.x <= 0 ? yle.j7 : yle.J5, this.j2), false));
        uoVar.setBounds(getScrollX(), getHeight() - Math.min(nm.M(52.0f), getHeight()), nm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        uoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new s6f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fj6.M0(2131743852, null));
            oke okeVar = new oke();
            okeVar.a |= 8;
            spannableStringBuilder3.setSpan(new pke(okeVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, fj6.M0(2131745868, null));
        }
    }

    @Override // ox3, org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        qx3 qx3Var = this.l2;
        uo uoVar = qx3Var.y;
        if (uoVar == null || this.i2 <= 0) {
            return;
        }
        uoVar.a();
        qx3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
