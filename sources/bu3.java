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
public final class bu3 extends zu3 {
    public final /* synthetic */ ave g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ eu3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu3(eu3 eu3Var, Context context, gla glaVar, ave aveVar, boolean z) {
        super(context, glaVar, null, 4, true, null);
        this.i0 = eu3Var;
        this.g0 = aveVar;
        this.h0 = z;
    }

    @Override // zu3
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // zu3
    public final boolean b() {
        return this.i0.s;
    }

    @Override // zu3
    public final int i() {
        return this.i0.a();
    }

    @Override // zu3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, md6.M0(2131744679, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new wef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(md6.M0(2131743788, null));
        ute uteVar = new ute();
        uteVar.a |= 8;
        spannableStringBuilder3.setSpan(new vte(uteVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, md6.M0(2131745868, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        eu3 eu3Var = this.i0;
        wo woVar = eu3Var.y;
        tm tmVar = eu3Var.w;
        if (tmVar != null) {
            woVar.u(tmVar.a(eve.u0(eu3Var.x <= 0 ? eve.j7 : eve.J5, this.g0), false));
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
