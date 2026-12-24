// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h04 extends g14 {
    public final /* synthetic */ h8c g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ k04 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h04(k04 k04Var, Context context, i6b i6bVar, h8c h8cVar, boolean z) {
        super(context, i6bVar, null, 4, true, null);
        this.i0 = k04Var;
        this.g0 = h8cVar;
        this.h0 = z;
    }

    @Override // g14
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // g14
    public final boolean b() {
        return this.i0.s;
    }

    @Override // g14
    public final int i() {
        return this.i0.a();
    }

    @Override // g14
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, xo6.M0(2131744712, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xo6.M0(2131743883, null));
        c7c c7cVar = new c7c();
        c7cVar.a |= 8;
        spannableStringBuilder3.setSpan(new d7c(c7cVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, xo6.M0(2131745898, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        k04 k04Var = this.i0;
        jp jpVar = k04Var.y;
        gn gnVar = k04Var.w;
        if (gnVar != null) {
            jpVar.u(gnVar.a(l8c.u0(k04Var.x <= 0 ? l8c.j7 : l8c.J5, this.g0), false));
        }
        int min = Math.min(cn.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -cn.M(1.0f);
        jpVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - cn.M((z ? 0 : 44) + 12), f + getHeight());
        jpVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
