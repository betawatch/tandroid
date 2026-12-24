// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bg4 extends t04 {
    public final gn i2;
    public int j2;
    public final jp k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ h8c m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg4(Activity activity, h8c h8cVar, int i, h8c h8cVar2) {
        super(activity, h8cVar);
        this.l2 = i;
        this.m2 = h8cVar2;
        this.i2 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.k2 = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.setCallback(this);
        jpVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(l8c.u0(this.j2 < 0 ? l8c.j7 : l8c.J5, this.m2), false);
        jp jpVar = this.k2;
        jpVar.u(a);
        jpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        jpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, xo6.M0(2131751667, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, xo6.M0(2131745898, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, x04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jp jpVar = this.k2;
        if (jpVar != null) {
            this.j2 = this.l2 - charSequence.length();
            jpVar.a();
            jpVar.t(this.j2 > 4 ? "" : String.valueOf(this.j2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.k2 || super.verifyDrawable(drawable);
    }
}
