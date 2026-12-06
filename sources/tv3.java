// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tv3 extends tw3 {
    public final /* synthetic */ nvb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ wv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv3(wv3 wv3Var, Context context, kua kuaVar, nvb nvbVar, boolean z) {
        super(context, kuaVar, null, 4, true, null);
        this.f0 = wv3Var;
        this.d0 = nvbVar;
        this.e0 = z;
    }

    @Override // tw3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // tw3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // tw3
    public final int i() {
        return this.f0.a();
    }

    @Override // tw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, fg6.M0(2131744861, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131748834, null));
        spannableStringBuilder2.setSpan(new vfc(ul.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fg6.M0(2131744032, null));
        jub jubVar = new jub();
        jubVar.a |= 8;
        spannableStringBuilder3.setSpan(new kub(jubVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, fg6.M0(2131746012, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        wv3 wv3Var = this.f0;
        zn znVar = wv3Var.y;
        yl ylVar = wv3Var.w;
        if (ylVar != null) {
            znVar.u(ylVar.a(svb.w0(wv3Var.x <= 0 ? svb.p7 : svb.P5, this.d0), false));
        }
        int min = Math.min(ul.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -ul.M(1.0f);
        znVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - ul.M((z ? 0 : 44) + 12), f + getHeight());
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
