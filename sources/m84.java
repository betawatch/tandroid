// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m84 extends ou3 {
    public final tm i2;
    public int j2;
    public final wo k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ ave m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m84(Activity activity, ave aveVar, int i, ave aveVar2) {
        super(activity, aveVar);
        this.l2 = i;
        this.m2 = aveVar2;
        this.i2 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.k2 = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.setCallback(this);
        woVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(eve.u0(this.j2 < 0 ? eve.j7 : eve.J5, this.m2), false);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new wef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, md6.M0(2131751667, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, md6.M0(2131745868, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView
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
