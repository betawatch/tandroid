// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class swe extends EditTextBoldCursor {
    public int Q1;
    public final en R1;
    public final hp S1;
    public final /* synthetic */ krd T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swe(Context context, krd krdVar) {
        super(context);
        this.T1 = krdVar;
        this.Q1 = 960;
        this.R1 = new en(this);
        hp hpVar = new hp(false, true, true);
        this.S1 = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        hpVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.R1.a(ord.u0(this.Q1 <= 0 ? ord.j7 : ord.J5, this.T1), false);
        hp hpVar = this.S1;
        hpVar.u(a);
        int M = an.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        hpVar.setBounds(M - an.M(48.0f), height - Math.min(an.M(44.0f), getHeight()), M, height);
        hpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hp hpVar = this.S1;
        if (hpVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        hpVar.a();
        int i4 = this.Q1;
        hpVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
