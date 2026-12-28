// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ax3 extends zx3 {
    public final /* synthetic */ wie g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ dx3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(dx3 dx3Var, Context context, zua zuaVar, wie wieVar, boolean z) {
        super(context, zuaVar, null, 4, true, null);
        this.i0 = dx3Var;
        this.g0 = wieVar;
        this.h0 = z;
    }

    @Override // zx3
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // zx3
    public final boolean b() {
        return this.i0.s;
    }

    @Override // zx3
    public final int i() {
        return this.i0.a();
    }

    @Override // zx3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ki6.M0(2131744715, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new a3f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743886, null));
        she sheVar = new she();
        sheVar.a |= 8;
        spannableStringBuilder3.setSpan(new the(sheVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ki6.M0(2131745901, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        dx3 dx3Var = this.i0;
        uo uoVar = dx3Var.y;
        rm rmVar = dx3Var.w;
        if (rmVar != null) {
            uoVar.u(rmVar.a(aje.u0(dx3Var.x <= 0 ? aje.j7 : aje.J5, this.g0), false));
        }
        int min = Math.min(nm.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -nm.M(1.0f);
        uoVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - nm.M((z ? 0 : 44) + 12), f + getHeight());
        uoVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
