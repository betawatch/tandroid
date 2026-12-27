// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b04 extends b14 {
    public final /* synthetic */ krd g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ e04 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b04(e04 e04Var, Context context, b6b b6bVar, krd krdVar, boolean z) {
        super(context, b6bVar, null, 4, true, null);
        this.i0 = e04Var;
        this.g0 = krdVar;
        this.h0 = z;
    }

    @Override // b14
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // b14
    public final boolean b() {
        return this.i0.s;
    }

    @Override // b14
    public final int i() {
        return this.i0.a();
    }

    @Override // b14
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, qo6.M0(2131744715, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new ice(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qo6.M0(2131743886, null));
        gqd gqdVar = new gqd();
        gqdVar.a |= 8;
        spannableStringBuilder3.setSpan(new hqd(gqdVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, qo6.M0(2131745901, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        e04 e04Var = this.i0;
        hp hpVar = e04Var.y;
        en enVar = e04Var.w;
        if (enVar != null) {
            hpVar.u(enVar.a(ord.u0(e04Var.x <= 0 ? ord.j7 : ord.J5, this.g0), false));
        }
        int min = Math.min(an.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -an.M(1.0f);
        hpVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - an.M((z ? 0 : 44) + 12), f + getHeight());
        hpVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
