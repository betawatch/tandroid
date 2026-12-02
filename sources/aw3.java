// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class aw3 extends zv3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ stb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ bw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw3(bw3 bw3Var, Context context, stb stbVar, int i, stb stbVar2, boolean z) {
        super(context, stbVar);
        this.i2 = bw3Var;
        this.f2 = i;
        this.g2 = stbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bw3 bw3Var = this.i2;
        tn tnVar = bw3Var.y;
        tnVar.u(bw3Var.w.a(xtb.v0(bw3Var.x <= 0 ? xtb.p7 : xtb.P5, this.g2), false));
        tnVar.setBounds(getScrollX(), getHeight() - Math.min(ol.M(52.0f), getHeight()), ol.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        tnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pf6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new zdc(ol.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(pf6.M0(2131744076, null));
            psb psbVar = new psb();
            psbVar.a |= 8;
            spannableStringBuilder3.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, pf6.M0(2131746051, null));
        }
    }

    @Override // zv3, org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        bw3 bw3Var = this.i2;
        tn tnVar = bw3Var.y;
        if (tnVar == null || this.f2 <= 0) {
            return;
        }
        tnVar.a();
        bw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
