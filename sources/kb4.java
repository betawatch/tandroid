// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kb4 extends yw3 {
    public final fm f2;
    public int g2;
    public final io h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ cyb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb4(Activity activity, cyb cybVar, int i, cyb cybVar2) {
        super(activity, cybVar);
        this.i2 = i;
        this.j2 = cybVar2;
        this.f2 = new fm(this);
        io ioVar = new io(false, true, true);
        this.h2 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.setCallback(this);
        ioVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(gyb.u0(this.g2 < 0 ? gyb.j7 : gyb.J5, this.j2), false);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new hic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, ki6.M0(2131751703, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ki6.M0(2131745979, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, cx3, android.widget.TextView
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
