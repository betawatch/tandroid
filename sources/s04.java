// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s04 extends r04 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ z6c j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ t04 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(t04 t04Var, Context context, z6c z6cVar, int i, z6c z6cVar2, boolean z) {
        super(context, z6cVar);
        this.l2 = t04Var;
        this.i2 = i;
        this.j2 = z6cVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        t04 t04Var = this.l2;
        jp jpVar = t04Var.y;
        jpVar.u(t04Var.w.a(d7c.u0(t04Var.x <= 0 ? d7c.j7 : d7c.J5, this.j2), false));
        jpVar.setBounds(getScrollX(), getHeight() - Math.min(cn.M(52.0f), getHeight()), cn.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        jpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new vrc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(uo6.M0(2131743886, null));
            v5c v5cVar = new v5c();
            v5cVar.a |= 8;
            spannableStringBuilder3.setSpan(new w5c(v5cVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, uo6.M0(2131745901, null));
        }
    }

    @Override // r04, org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        t04 t04Var = this.l2;
        jp jpVar = t04Var.y;
        if (jpVar == null || this.i2 <= 0) {
            return;
        }
        jpVar.a();
        t04Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
