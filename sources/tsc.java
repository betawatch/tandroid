// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class tsc extends EditTextBoldCursor {
    public int N1;
    public final kl O1;
    public final gn P1;
    public final /* synthetic */ kqb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsc(Context context, kqb kqbVar) {
        super(context);
        this.Q1 = kqbVar;
        this.N1 = 960;
        this.O1 = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.P1 = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        gnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(pqb.v0(this.N1 <= 0 ? pqb.p7 : pqb.P5, this.Q1), false);
        gn gnVar = this.P1;
        gnVar.u(a);
        int M = gl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        gnVar.setBounds(M - gl.M(48.0f), height - Math.min(gl.M(44.0f), getHeight()), M, height);
        gnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        gn gnVar = this.P1;
        if (gnVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        gnVar.a();
        int i4 = this.N1;
        gnVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
