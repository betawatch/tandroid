// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tu3 extends tv3 {
    public final /* synthetic */ atb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ wu3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu3(wu3 wu3Var, Context context, wra wraVar, atb atbVar, boolean z) {
        super(context, wraVar, null, 4, true, null);
        this.f0 = wu3Var;
        this.d0 = atbVar;
        this.e0 = z;
    }

    @Override // tv3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // tv3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // tv3
    public final int i() {
        return this.f0.a();
    }

    @Override // tv3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ue6.M0(2131744909, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new edc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ue6.M0(2131744080, null));
        wrb wrbVar = new wrb();
        wrbVar.a |= 8;
        spannableStringBuilder3.setSpan(new xrb(wrbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ue6.M0(2131746054, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        wu3 wu3Var = this.f0;
        gn gnVar = wu3Var.y;
        kl klVar = wu3Var.w;
        if (klVar != null) {
            gnVar.u(klVar.a(etb.v0(wu3Var.x <= 0 ? etb.p7 : etb.P5, this.d0), false));
        }
        int min = Math.min(gl.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -gl.M(1.0f);
        gnVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - gl.M((z ? 0 : 44) + 12), f + getHeight());
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
