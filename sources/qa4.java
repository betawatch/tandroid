// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qa4 extends fw3 {
    public final yl f2;
    public int g2;
    public final zn h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ nvb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa4(Activity activity, nvb nvbVar, int i, nvb nvbVar2) {
        super(activity, nvbVar);
        this.i2 = i;
        this.j2 = nvbVar2;
        this.f2 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.h2 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.setCallback(this);
        znVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(svb.w0(this.g2 < 0 ? svb.p7 : svb.P5, this.j2), false);
        zn znVar = this.h2;
        znVar.u(a);
        znVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        znVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
        spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, fg6.M0(2131751702, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, fg6.M0(2131746012, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zn znVar = this.h2;
        if (znVar != null) {
            this.g2 = this.i2 - charSequence.length();
            znVar.a();
            znVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
