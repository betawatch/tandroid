// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iw3 extends hw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ ewb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ jw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw3(jw3 jw3Var, Context context, ewb ewbVar, int i, ewb ewbVar2, boolean z) {
        super(context, ewbVar);
        this.i2 = jw3Var;
        this.f2 = i;
        this.g2 = ewbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        jw3 jw3Var = this.i2;
        ho hoVar = jw3Var.y;
        hoVar.u(jw3Var.w.a(jwb.w0(jw3Var.x <= 0 ? jwb.p7 : jwb.P5, this.g2), false));
        hoVar.setBounds(getScrollX(), getHeight() - Math.min(am.M(52.0f), getHeight()), am.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        hoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
            spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(jh6.M0(2131744009, null));
            bvb bvbVar = new bvb();
            bvbVar.a |= 8;
            spannableStringBuilder3.setSpan(new cvb(bvbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, jh6.M0(2131745995, null));
        }
    }

    @Override // hw3, org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jw3 jw3Var = this.i2;
        ho hoVar = jw3Var.y;
        if (hoVar == null || this.f2 <= 0) {
            return;
        }
        hoVar.a();
        jw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
