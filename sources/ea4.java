// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ea4 extends xv3 {
    public final tm i2;
    public int j2;
    public final wo k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ wue m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea4(Activity activity, wue wueVar, int i, wue wueVar2) {
        super(activity, wueVar);
        this.l2 = i;
        this.m2 = wueVar2;
        this.i2 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.k2 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(ave.u0(this.j2 < 0 ? ave.j7 : ave.J5, this.m2), false);
        wo woVar = this.k2;
        woVar.u(a);
        woVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        woVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, rf6.M0(2131751667, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, rf6.M0(2131745868, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        wo woVar = this.k2;
        if (woVar != null) {
            this.j2 = this.l2 - charSequence.length();
            woVar.a();
            woVar.t(this.j2 > 4 ? "" : String.valueOf(this.j2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.k2 || super.verifyDrawable(drawable);
    }
}
