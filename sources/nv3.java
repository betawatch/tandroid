// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nv3 extends nw3 {
    public final /* synthetic */ stb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ qv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(qv3 qv3Var, Context context, psa psaVar, stb stbVar, boolean z) {
        super(context, psaVar, null, 4, true, null);
        this.f0 = qv3Var;
        this.d0 = stbVar;
        this.e0 = z;
    }

    @Override // nw3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // nw3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // nw3
    public final int i() {
        return this.f0.a();
    }

    @Override // nw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, pf6.M0(2131744905, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(ol.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(pf6.M0(2131744076, null));
        psb psbVar = new psb();
        psbVar.a |= 8;
        spannableStringBuilder3.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, pf6.M0(2131746051, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        qv3 qv3Var = this.f0;
        tn tnVar = qv3Var.y;
        sl slVar = qv3Var.w;
        if (slVar != null) {
            tnVar.u(slVar.a(xtb.v0(qv3Var.x <= 0 ? xtb.p7 : xtb.P5, this.d0), false));
        }
        int min = Math.min(ol.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -ol.M(1.0f);
        tnVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - ol.M((z ? 0 : 44) + 12), f + getHeight());
        tnVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
