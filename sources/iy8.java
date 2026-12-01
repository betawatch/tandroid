// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iy8 extends fv3 {
    public final kl f2;
    public int g2;
    public final gn h2;
    public final /* synthetic */ xy8 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy8(xy8 xy8Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.i2 = xy8Var;
        this.f2 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.h2 = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.setCallback(this);
        gnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(etb.v0(this.g2 < 0 ? etb.p7 : etb.P5, this.i2.f), false);
        gn gnVar = this.h2;
        gnVar.u(a);
        gnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        gnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.h2;
        if (gnVar != null) {
            this.g2 = 12 - charSequence.length();
            gnVar.a();
            gnVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
