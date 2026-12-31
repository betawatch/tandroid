// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bzf extends EditTextBoldCursor {
    public int Q1;
    public final tm R1;
    public final wo S1;
    public final /* synthetic */ wue T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzf(Context context, wue wueVar) {
        super(context);
        this.T1 = wueVar;
        this.Q1 = 960;
        this.R1 = new tm(this);
        wo woVar = new wo(false, true, true);
        this.S1 = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        woVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.R1.a(ave.u0(this.Q1 <= 0 ? ave.j7 : ave.J5, this.T1), false);
        wo woVar = this.S1;
        woVar.u(a);
        int M = pm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        woVar.setBounds(M - pm.M(48.0f), height - Math.min(pm.M(44.0f), getHeight()), M, height);
        woVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        wo woVar = this.S1;
        if (woVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        woVar.a();
        int i4 = this.Q1;
        woVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
