// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lv3 extends jw3 {
    public final /* synthetic */ wue g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ nv3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv3(nv3 nv3Var, Context context, cqa cqaVar, wue wueVar, boolean z) {
        super(context, cqaVar, null, 4, true, null);
        this.i0 = nv3Var;
        this.g0 = wueVar;
        this.h0 = z;
    }

    @Override // jw3
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // jw3
    public final boolean b() {
        return this.i0.s;
    }

    @Override // jw3
    public final int i() {
        return this.i0.a();
    }

    @Override // jw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, rf6.M0(2131744680, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.M0(2131743850, null));
        qte qteVar = new qte();
        qteVar.a |= 8;
        spannableStringBuilder3.setSpan(new rte(qteVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, rf6.M0(2131745868, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        nv3 nv3Var = this.i0;
        wo woVar = nv3Var.y;
        tm tmVar = nv3Var.w;
        if (tmVar != null) {
            woVar.u(tmVar.a(ave.u0(nv3Var.x <= 0 ? ave.j7 : ave.J5, this.g0), false));
        }
        int min = Math.min(pm.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -pm.M(1.0f);
        woVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - pm.M((z ? 0 : 44) + 12), f + getHeight());
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
