// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ov3 extends ow3 {
    public final /* synthetic */ stb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ rv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov3(rv3 rv3Var, Context context, psa psaVar, stb stbVar, boolean z) {
        super(context, psaVar, null, 4, true, null);
        this.f0 = rv3Var;
        this.d0 = stbVar;
        this.e0 = z;
    }

    @Override // ow3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // ow3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // ow3
    public final int i() {
        return this.f0.a();
    }

    @Override // ow3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, qf6.M0(2131744903, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qf6.M0(2131744074, null));
        psb psbVar = new psb();
        psbVar.a |= 8;
        spannableStringBuilder3.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, qf6.M0(2131746051, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        rv3 rv3Var = this.f0;
        un unVar = rv3Var.y;
        tl tlVar = rv3Var.w;
        if (tlVar != null) {
            unVar.u(tlVar.a(wtb.v0(rv3Var.x <= 0 ? wtb.p7 : wtb.P5, this.d0), false));
        }
        int min = Math.min(pl.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -pl.M(1.0f);
        unVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - pl.M((z ? 0 : 44) + 12), f + getHeight());
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
