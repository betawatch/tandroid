// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mw3 extends mx3 {
    public final /* synthetic */ ayb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ pw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw3(pw3 pw3Var, Context context, nwa nwaVar, ayb aybVar, boolean z) {
        super(context, nwaVar, null, 4, true, null);
        this.f0 = pw3Var;
        this.d0 = aybVar;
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
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ii6.M0(2131744822, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new fic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ii6.M0(2131743993, null));
        xwb xwbVar = new xwb();
        xwbVar.a |= 8;
        spannableStringBuilder3.setSpan(new ywb(xwbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ii6.M0(2131745979, null));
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
            ioVar.u(fmVar.a(eyb.u0(pw3Var.x <= 0 ? eyb.j7 : eyb.J5, this.d0), false));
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
