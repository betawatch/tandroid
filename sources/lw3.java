// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lw3 extends lx3 {
    public final /* synthetic */ yxb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ ow3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw3(ow3 ow3Var, Context context, mwa mwaVar, yxb yxbVar, boolean z) {
        super(context, mwaVar, null, 4, true, null);
        this.f0 = ow3Var;
        this.d0 = yxbVar;
        this.e0 = z;
    }

    @Override // lx3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // lx3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // lx3
    public final int i() {
        return this.f0.a();
    }

    @Override // lx3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, hi6.M0(2131744822, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hi6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new dic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(hi6.M0(2131743993, null));
        vwb vwbVar = new vwb();
        vwbVar.a |= 8;
        spannableStringBuilder3.setSpan(new wwb(vwbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, hi6.M0(2131745979, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        ow3 ow3Var = this.f0;
        io ioVar = ow3Var.y;
        fm fmVar = ow3Var.w;
        if (fmVar != null) {
            ioVar.u(fmVar.a(cyb.u0(ow3Var.x <= 0 ? cyb.j7 : cyb.J5, this.d0), false));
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
