// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nv3 extends nw3 {
    public final /* synthetic */ rtb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ qv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(qv3 qv3Var, Context context, osa osaVar, rtb rtbVar, boolean z) {
        super(context, osaVar, null, 4, true, null);
        this.f0 = qv3Var;
        this.d0 = rtbVar;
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
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, of6.M0(2131744905, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new ydc(ol.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(of6.M0(2131744076, null));
        osb osbVar = new osb();
        osbVar.a |= 8;
        spannableStringBuilder3.setSpan(new psb(osbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, of6.M0(2131746051, null));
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
            tnVar.u(slVar.a(wtb.v0(qv3Var.x <= 0 ? wtb.p7 : wtb.P5, this.d0), false));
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
