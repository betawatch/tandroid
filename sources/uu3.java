// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uu3 extends uv3 {
    public final /* synthetic */ ysb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ xu3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu3(xu3 xu3Var, Context context, vra vraVar, ysb ysbVar, boolean z) {
        super(context, vraVar, null, 4, true, null);
        this.f0 = xu3Var;
        this.d0 = ysbVar;
        this.e0 = z;
    }

    @Override // uv3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // uv3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // uv3
    public final int i() {
        return this.f0.a();
    }

    @Override // uv3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, ve6.M0(2131744911, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new cdc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ve6.M0(2131744082, null));
        urb urbVar = new urb();
        urbVar.a |= 8;
        spannableStringBuilder3.setSpan(new vrb(urbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, ve6.M0(2131746056, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        xu3 xu3Var = this.f0;
        gn gnVar = xu3Var.y;
        kl klVar = xu3Var.w;
        if (klVar != null) {
            gnVar.u(klVar.a(ctb.v0(xu3Var.x <= 0 ? ctb.p7 : ctb.P5, this.d0), false));
        }
        int min = Math.min(gl.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -gl.M(1.0f);
        gnVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - gl.M((z ? 0 : 44) + 12), f + getHeight());
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
