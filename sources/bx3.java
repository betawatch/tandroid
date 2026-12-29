// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bx3 extends ay3 {
    public final /* synthetic */ ule g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ ex3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(ex3 ex3Var, Context context, uwa uwaVar, ule uleVar, boolean z) {
        super(context, uwaVar, null, 4, true, null);
        this.i0 = ex3Var;
        this.g0 = uleVar;
        this.h0 = z;
    }

    @Override // ay3
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // ay3
    public final boolean b() {
        return this.i0.s;
    }

    @Override // ay3
    public final int i() {
        return this.i0.a();
    }

    @Override // ay3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, fj6.M0(2131744682, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new s6f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fj6.M0(2131743852, null));
        oke okeVar = new oke();
        okeVar.a |= 8;
        spannableStringBuilder3.setSpan(new pke(okeVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, fj6.M0(2131745868, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        ex3 ex3Var = this.i0;
        uo uoVar = ex3Var.y;
        rm rmVar = ex3Var.w;
        if (rmVar != null) {
            uoVar.u(rmVar.a(yle.u0(ex3Var.x <= 0 ? yle.j7 : yle.J5, this.g0), false));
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
