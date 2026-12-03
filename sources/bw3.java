// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bw3 extends aw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ stb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ cw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw3(cw3 cw3Var, Context context, stb stbVar, int i, stb stbVar2, boolean z) {
        super(context, stbVar);
        this.i2 = cw3Var;
        this.f2 = i;
        this.g2 = stbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        cw3 cw3Var = this.i2;
        un unVar = cw3Var.y;
        unVar.u(cw3Var.w.a(wtb.v0(cw3Var.x <= 0 ? wtb.p7 : wtb.P5, this.g2), false));
        unVar.setBounds(getScrollX(), getHeight() - Math.min(pl.M(52.0f), getHeight()), pl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new zdc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qf6.M0(2131744074, null));
            psb psbVar = new psb();
            psbVar.a |= 8;
            spannableStringBuilder3.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, qf6.M0(2131746051, null));
        }
    }

    @Override // aw3, org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        cw3 cw3Var = this.i2;
        un unVar = cw3Var.y;
        if (unVar == null || this.f2 <= 0) {
            return;
        }
        unVar.a();
        cw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
