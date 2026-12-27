// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tf4 extends n04 {
    public final en i2;
    public int j2;
    public final hp k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ bqd m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf4(Activity activity, bqd bqdVar, int i, bqd bqdVar2) {
        super(activity, bqdVar);
        this.l2 = i;
        this.m2 = bqdVar2;
        this.i2 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.k2 = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.setCallback(this);
        hpVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(fqd.u0(this.j2 < 0 ? fqd.j7 : fqd.J5, this.m2), false);
        hp hpVar = this.k2;
        hpVar.u(a);
        hpVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new wae(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, oo6.M0(2131751667, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, oo6.M0(2131745901, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hp hpVar = this.k2;
        if (hpVar != null) {
            this.j2 = this.l2 - charSequence.length();
            hpVar.a();
            hpVar.t(this.j2 > 4 ? "" : String.valueOf(this.j2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.k2 || super.verifyDrawable(drawable);
    }
}
