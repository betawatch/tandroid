// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ma4 extends bw3 {
    public final tl f2;
    public int g2;
    public final un h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ hvb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma4(Activity activity, hvb hvbVar, int i, hvb hvbVar2) {
        super(activity, hvbVar);
        this.i2 = i;
        this.j2 = hvbVar2;
        this.f2 = new tl(this);
        un unVar = new un(false, true, true);
        this.h2 = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.setCallback(this);
        unVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(lvb.v0(this.g2 < 0 ? lvb.p7 : lvb.P5, this.j2), false);
        un unVar = this.h2;
        unVar.u(a);
        unVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ofc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, ag6.M0(2131751701, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ag6.M0(2131746011, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.h2;
        if (unVar != null) {
            this.g2 = this.i2 - charSequence.length();
            unVar.a();
            unVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
