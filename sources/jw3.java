// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jw3 extends jx3 {
    public final /* synthetic */ rxb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ mw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw3(mw3 mw3Var, Context context, jwa jwaVar, rxb rxbVar, boolean z) {
        super(context, jwaVar, null, 4, true, null);
        this.f0 = mw3Var;
        this.d0 = rxbVar;
        this.e0 = z;
    }

    @Override // jx3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // jx3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // jx3
    public final int i() {
        return this.f0.a();
    }

    @Override // jx3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, fi6.M0(2131744822, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fi6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new whc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fi6.M0(2131743993, null));
        owb owbVar = new owb();
        owbVar.a |= 8;
        spannableStringBuilder3.setSpan(new pwb(owbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, fi6.M0(2131745979, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        mw3 mw3Var = this.f0;
        io ioVar = mw3Var.y;
        fm fmVar = mw3Var.w;
        if (fmVar != null) {
            ioVar.u(fmVar.a(vxb.u0(mw3Var.x <= 0 ? vxb.j7 : vxb.J5, this.d0), false));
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
