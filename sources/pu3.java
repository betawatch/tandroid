// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pu3 extends ou3 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ ave j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ qu3 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu3(qu3 qu3Var, Context context, ave aveVar, int i, ave aveVar2, boolean z) {
        super(context, aveVar);
        this.l2 = qu3Var;
        this.i2 = i;
        this.j2 = aveVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qu3 qu3Var = this.l2;
        wo woVar = qu3Var.y;
        woVar.u(qu3Var.w.a(eve.u0(qu3Var.x <= 0 ? eve.j7 : eve.J5, this.j2), false));
        woVar.setBounds(getScrollX(), getHeight() - Math.min(pm.M(52.0f), getHeight()), pm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        woVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new wef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(md6.M0(2131743788, null));
            ute uteVar = new ute();
            uteVar.a |= 8;
            spannableStringBuilder3.setSpan(new vte(uteVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, md6.M0(2131745868, null));
        }
    }

    @Override // ou3, org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        qu3 qu3Var = this.l2;
        wo woVar = qu3Var.y;
        if (woVar == null || this.i2 <= 0) {
            return;
        }
        woVar.a();
        qu3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
