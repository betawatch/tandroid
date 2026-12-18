// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mz3 extends lz3 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ f6c j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ nz3 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz3(nz3 nz3Var, Context context, f6c f6cVar, int i, f6c f6cVar2, boolean z) {
        super(context, f6cVar);
        this.l2 = nz3Var;
        this.i2 = i;
        this.j2 = f6cVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nz3 nz3Var = this.l2;
        jo joVar = nz3Var.y;
        joVar.u(nz3Var.w.a(j6c.u0(nz3Var.x <= 0 ? j6c.j7 : j6c.J5, this.j2), false));
        joVar.setBounds(getScrollX(), getHeight() - Math.min(cm.M(52.0f), getHeight()), cm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        joVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
            spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(on6.M0(2131743957, null));
            a5c a5cVar = new a5c();
            a5cVar.a |= 8;
            spannableStringBuilder3.setSpan(new b5c(a5cVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, on6.M0(2131745943, null));
        }
    }

    @Override // lz3, org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        nz3 nz3Var = this.l2;
        jo joVar = nz3Var.y;
        if (joVar == null || this.i2 <= 0) {
            return;
        }
        joVar.a();
        nz3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
