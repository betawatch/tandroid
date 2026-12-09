// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kw3 extends jw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ iwb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ lw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw3(lw3 lw3Var, Context context, iwb iwbVar, int i, iwb iwbVar2, boolean z) {
        super(context, iwbVar);
        this.i2 = lw3Var;
        this.f2 = i;
        this.g2 = iwbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lw3 lw3Var = this.i2;
        ho hoVar = lw3Var.y;
        hoVar.u(lw3Var.w.a(nwb.w0(lw3Var.x <= 0 ? nwb.p7 : nwb.P5, this.g2), false));
        hoVar.setBounds(getScrollX(), getHeight() - Math.min(bm.M(52.0f), getHeight()), bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
            spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
            spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(kh6.M0(2131744023, null));
            fvb fvbVar = new fvb();
            fvbVar.a |= 8;
            spannableStringBuilder3.setSpan(new gvb(fvbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, kh6.M0(2131746003, null));
        }
    }

    @Override // jw3, org.telegram.ui.Components.EditTextBoldCursor, ow3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ow3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        lw3 lw3Var = this.i2;
        ho hoVar = lw3Var.y;
        if (hoVar == null || this.f2 <= 0) {
            return;
        }
        hoVar.a();
        lw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
