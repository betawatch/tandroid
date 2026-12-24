// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ax3 extends zw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ k0c g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ bx3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(bx3 bx3Var, Context context, k0c k0cVar, int i, k0c k0cVar2, boolean z) {
        super(context, k0cVar);
        this.i2 = bx3Var;
        this.f2 = i;
        this.g2 = k0cVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bx3 bx3Var = this.i2;
        io ioVar = bx3Var.y;
        ioVar.u(bx3Var.w.a(p0c.u0(bx3Var.x <= 0 ? p0c.j7 : p0c.J5, this.g2), false));
        ioVar.setBounds(getScrollX(), getHeight() - Math.min(bm.M(52.0f), getHeight()), bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131748759, null));
            spannableStringBuilder2.setSpan(new vkc(bm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(wi6.M0(2131743914, null));
            gzb gzbVar = new gzb();
            gzbVar.a |= 8;
            spannableStringBuilder3.setSpan(new hzb(gzbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, wi6.M0(2131745929, null));
        }
    }

    @Override // zw3, org.telegram.ui.Components.EditTextBoldCursor, ex3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ex3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        bx3 bx3Var = this.i2;
        io ioVar = bx3Var.y;
        if (ioVar == null || this.f2 <= 0) {
            return;
        }
        ioVar.a();
        bx3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
