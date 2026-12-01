// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t94 extends gv3 {
    public final kl f2;
    public int g2;
    public final gn h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ ysb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t94(Activity activity, ysb ysbVar, int i, ysb ysbVar2) {
        super(activity, ysbVar);
        this.i2 = i;
        this.j2 = ysbVar2;
        this.f2 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.h2 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(ctb.v0(this.g2 < 0 ? ctb.p7 : ctb.P5, this.j2), false);
        gn gnVar = this.h2;
        gnVar.u(a);
        gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        gnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new cdc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, ve6.M0(2131751701, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ve6.M0(2131746056, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.h2;
        if (gnVar != null) {
            this.g2 = this.i2 - charSequence.length();
            gnVar.a();
            gnVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
