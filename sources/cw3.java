// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cw3 extends bw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ hvb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ dw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw3(dw3 dw3Var, Context context, hvb hvbVar, int i, hvb hvbVar2, boolean z) {
        super(context, hvbVar);
        this.i2 = dw3Var;
        this.f2 = i;
        this.g2 = hvbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        dw3 dw3Var = this.i2;
        un unVar = dw3Var.y;
        unVar.u(dw3Var.w.a(lvb.v0(dw3Var.x <= 0 ? lvb.p7 : lvb.P5, this.g2), false));
        unVar.setBounds(getScrollX(), getHeight() - Math.min(pl.M(52.0f), getHeight()), pl.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753656, null));
            spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131748833, null));
            spannableStringBuilder2.setSpan(new ofc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ag6.M0(2131744031, null));
            cub cubVar = new cub();
            cubVar.a |= 8;
            spannableStringBuilder3.setSpan(new dub(cubVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ag6.M0(2131746011, null));
        }
    }

    @Override // bw3, org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        dw3 dw3Var = this.i2;
        un unVar = dw3Var.y;
        if (unVar == null || this.f2 <= 0) {
            return;
        }
        unVar.a();
        dw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
