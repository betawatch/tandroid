// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fc4 extends ox3 {
    public final rm i2;
    public int j2;
    public final uo k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ ule m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc4(Activity activity, ule uleVar, int i, ule uleVar2) {
        super(activity, uleVar);
        this.l2 = i;
        this.m2 = uleVar2;
        this.i2 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.k2 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.setCallback(this);
        uoVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(yle.u0(this.j2 < 0 ? yle.j7 : yle.J5, this.m2), false);
        uo uoVar = this.k2;
        uoVar.u(a);
        uoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        uoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new s6f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, fj6.M0(2131751667, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, fj6.M0(2131745868, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.k2;
        if (uoVar != null) {
            this.j2 = this.l2 - charSequence.length();
            uoVar.a();
            uoVar.t(this.j2 > 4 ? "" : String.valueOf(this.j2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.k2 || super.verifyDrawable(drawable);
    }
}
