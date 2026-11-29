// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p94 extends gv3 {
    public final lm f2;
    public int g2;
    public final io h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ wqb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p94(Activity activity, wqb wqbVar, int i, wqb wqbVar2) {
        super(activity, wqbVar);
        this.i2 = i;
        this.j2 = wqbVar2;
        this.f2 = new lm(this);
        io ioVar = new io(false, true, true);
        this.h2 = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(brb.v0(this.g2 < 0 ? brb.p7 : brb.P5, this.j2), false);
        io ioVar = this.h2;
        ioVar.u(a);
        ioVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, nd6.M0(2131751677, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, nd6.M0(2131746032, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.h2;
        if (ioVar != null) {
            this.g2 = this.i2 - charSequence.length();
            ioVar.a();
            ioVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
