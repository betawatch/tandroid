// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bcd extends EditTextBoldCursor {
    public int Q1;
    public final gn R1;
    public final jp S1;
    public final /* synthetic */ z6c T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bcd(Context context, z6c z6cVar) {
        super(context);
        this.T1 = z6cVar;
        this.Q1 = 960;
        this.R1 = new gn(this);
        jp jpVar = new jp(false, true, true);
        this.S1 = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        jpVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.R1.a(d7c.u0(this.Q1 <= 0 ? d7c.j7 : d7c.J5, this.T1), false);
        jp jpVar = this.S1;
        jpVar.u(a);
        int M = cn.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        jpVar.setBounds(M - cn.M(48.0f), height - Math.min(cn.M(44.0f), getHeight()), M, height);
        jpVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jp jpVar = this.S1;
        if (jpVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        jpVar.a();
        int i4 = this.Q1;
        jpVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
