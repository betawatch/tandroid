// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mw3 extends mx3 {
    public final /* synthetic */ cyb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ pw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw3(pw3 pw3Var, Context context, pwa pwaVar, cyb cybVar, boolean z) {
        super(context, pwaVar, null, 4, true, null);
        this.f0 = pw3Var;
        this.d0 = cybVar;
        this.e0 = z;
    }

    @Override // mx3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // mx3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // mx3
    public final int i() {
        return this.f0.a();
    }

    @Override // mx3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ki6.M0(2131744822, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new hic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743993, null));
        zwb zwbVar = new zwb();
        zwbVar.a |= 8;
        spannableStringBuilder3.setSpan(new axb(zwbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ki6.M0(2131745979, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        pw3 pw3Var = this.f0;
        io ioVar = pw3Var.y;
        fm fmVar = pw3Var.w;
        if (fmVar != null) {
            ioVar.u(fmVar.a(gyb.u0(pw3Var.x <= 0 ? gyb.j7 : gyb.J5, this.d0), false));
        }
        int min = Math.min(bm.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -bm.M(1.0f);
        ioVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - bm.M((z ? 0 : 44) + 12), f + getHeight());
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
