// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hv3 extends gv3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ wqb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ iv3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv3(iv3 iv3Var, Context context, wqb wqbVar, int i, wqb wqbVar2, boolean z) {
        super(context, wqbVar);
        this.i2 = iv3Var;
        this.f2 = i;
        this.g2 = wqbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        iv3 iv3Var = this.i2;
        io ioVar = iv3Var.y;
        ioVar.u(iv3Var.w.a(brb.v0(iv3Var.x <= 0 ? brb.p7 : brb.P5, this.g2), false));
        ioVar.setBounds(getScrollX(), getHeight() - Math.min(hm.L(52.0f), getHeight()), hm.L(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
            spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
            spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(nd6.M0(2131744058, null));
            spb spbVar = new spb();
            spbVar.a |= 8;
            spannableStringBuilder3.setSpan(new tpb(spbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, nd6.M0(2131746032, null));
        }
    }

    @Override // gv3, org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        iv3 iv3Var = this.i2;
        io ioVar = iv3Var.y;
        if (ioVar == null || this.f2 <= 0) {
            return;
        }
        ioVar.a();
        iv3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
