// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pv3 extends pw3 {
    public final /* synthetic */ hvb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ sv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv3(sv3 sv3Var, Context context, bua buaVar, hvb hvbVar, boolean z) {
        super(context, buaVar, null, 4, true, null);
        this.f0 = sv3Var;
        this.d0 = hvbVar;
        this.e0 = z;
    }

    @Override // pw3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // pw3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // pw3
    public final int i() {
        return this.f0.a();
    }

    @Override // pw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ag6.M0(2131744860, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ofc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ag6.M0(2131744031, null));
        cub cubVar = new cub();
        cubVar.a |= 8;
        spannableStringBuilder3.setSpan(new dub(cubVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ag6.M0(2131746011, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        sv3 sv3Var = this.f0;
        un unVar = sv3Var.y;
        tl tlVar = sv3Var.w;
        if (tlVar != null) {
            unVar.u(tlVar.a(lvb.v0(sv3Var.x <= 0 ? lvb.p7 : lvb.P5, this.d0), false));
        }
        int min = Math.min(pl.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -pl.M(1.0f);
        unVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - pl.M((z ? 0 : 44) + 12), f + getHeight());
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
