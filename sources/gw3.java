// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gw3 extends fw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ nvb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ hw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw3(hw3 hw3Var, Context context, nvb nvbVar, int i, nvb nvbVar2, boolean z) {
        super(context, nvbVar);
        this.i2 = hw3Var;
        this.f2 = i;
        this.g2 = nvbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hw3 hw3Var = this.i2;
        zn znVar = hw3Var.y;
        znVar.u(hw3Var.w.a(svb.w0(hw3Var.x <= 0 ? svb.p7 : svb.P5, this.g2), false));
        znVar.setBounds(getScrollX(), getHeight() - Math.min(ul.M(52.0f), getHeight()), ul.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        znVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
            spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
            spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fg6.M0(2131744032, null));
            jub jubVar = new jub();
            jubVar.a |= 8;
            spannableStringBuilder3.setSpan(new kub(jubVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, fg6.M0(2131746012, null));
        }
    }

    @Override // fw3, org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hw3 hw3Var = this.i2;
        zn znVar = hw3Var.y;
        if (znVar == null || this.f2 <= 0) {
            return;
        }
        znVar.a();
        hw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
