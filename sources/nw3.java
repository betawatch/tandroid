// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nw3 extends nx3 {
    public final /* synthetic */ k0c d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ qw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw3(qw3 qw3Var, Context context, oya oyaVar, k0c k0cVar, boolean z) {
        super(context, oyaVar, null, 4, true, null);
        this.f0 = qw3Var;
        this.d0 = k0cVar;
        this.e0 = z;
    }

    @Override // nx3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // nx3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // nx3
    public final int i() {
        return this.f0.a();
    }

    @Override // nx3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, wi6.M0(2131744743, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131748759, null));
        spannableStringBuilder2.setSpan(new vkc(bm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(wi6.M0(2131743914, null));
        gzb gzbVar = new gzb();
        gzbVar.a |= 8;
        spannableStringBuilder3.setSpan(new hzb(gzbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, wi6.M0(2131745929, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        qw3 qw3Var = this.f0;
        io ioVar = qw3Var.y;
        fm fmVar = qw3Var.w;
        if (fmVar != null) {
            ioVar.u(fmVar.a(p0c.u0(qw3Var.x <= 0 ? p0c.j7 : p0c.J5, this.d0), false));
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
