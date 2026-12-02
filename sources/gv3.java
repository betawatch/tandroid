// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gv3 extends fv3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ atb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ hv3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv3(hv3 hv3Var, Context context, atb atbVar, int i, atb atbVar2, boolean z) {
        super(context, atbVar);
        this.i2 = hv3Var;
        this.f2 = i;
        this.g2 = atbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hv3 hv3Var = this.i2;
        gn gnVar = hv3Var.y;
        gnVar.u(hv3Var.w.a(etb.v0(hv3Var.x <= 0 ? etb.p7 : etb.P5, this.g2), false));
        gnVar.setBounds(getScrollX(), getHeight() - Math.min(gl.M(52.0f), getHeight()), gl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        gnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new edc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ue6.M0(2131744077, null));
            wrb wrbVar = new wrb();
            wrbVar.a |= 8;
            spannableStringBuilder3.setSpan(new xrb(wrbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ue6.M0(2131746051, null));
        }
    }

    @Override // fv3, org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hv3 hv3Var = this.i2;
        gn gnVar = hv3Var.y;
        if (gnVar == null || this.f2 <= 0) {
            return;
        }
        gnVar.a();
        hv3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
