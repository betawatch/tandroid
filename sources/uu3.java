// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uu3 extends qv3 {
    public final /* synthetic */ wqb W;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ xu3 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu3(xu3 xu3Var, Context context, rpa rpaVar, wqb wqbVar, boolean z) {
        super(context, rpaVar, null, 4, true, null);
        this.b0 = xu3Var;
        this.W = wqbVar;
        this.a0 = z;
    }

    @Override // qv3
    public final boolean a() {
        return this.b0.r && super.a();
    }

    @Override // qv3
    public final boolean b() {
        return this.b0.s;
    }

    @Override // qv3
    public final int h() {
        return this.b0.a();
    }

    @Override // qv3
    public final void i(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, nd6.M0(2131744887, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(nd6.M0(2131744058, null));
        spb spbVar = new spb();
        spbVar.a |= 8;
        spannableStringBuilder3.setSpan(new tpb(spbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, nd6.M0(2131746032, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        xu3 xu3Var = this.b0;
        io ioVar = xu3Var.y;
        lm lmVar = xu3Var.w;
        if (lmVar != null) {
            ioVar.u(lmVar.a(brb.v0(xu3Var.x <= 0 ? brb.p7 : brb.P5, this.W), false));
        }
        int min = Math.min(hm.L(48.0f), getHeight());
        boolean z = this.a0;
        float f = z ? 0.0f : -hm.L(1.0f);
        ioVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - hm.L((z ? 0 : 44) + 12), f + getHeight());
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b0.y || super.verifyDrawable(drawable);
    }
}
