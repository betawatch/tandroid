// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ta4 extends hw3 {
    public final em f2;
    public int g2;
    public final ho h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ ewb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta4(Activity activity, ewb ewbVar, int i, ewb ewbVar2) {
        super(activity, ewbVar);
        this.i2 = i;
        this.j2 = ewbVar2;
        this.f2 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.h2 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.setCallback(this);
        hoVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(jwb.w0(this.g2 < 0 ? jwb.p7 : jwb.P5, this.j2), false);
        ho hoVar = this.h2;
        hoVar.u(a);
        hoVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        hoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
        spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, jh6.M0(2131751703, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, jh6.M0(2131745995, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ho hoVar = this.h2;
        if (hoVar != null) {
            this.g2 = this.i2 - charSequence.length();
            hoVar.a();
            hoVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
