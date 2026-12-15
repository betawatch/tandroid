// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m0d extends EditTextBoldCursor {
    public int N1;
    public final fm O1;
    public final io P1;
    public final /* synthetic */ yxb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0d(Context context, yxb yxbVar) {
        super(context);
        this.Q1 = yxbVar;
        this.N1 = 960;
        this.O1 = new fm(this);
        io ioVar = new io(false, true, true);
        this.P1 = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        ioVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(cyb.u0(this.N1 <= 0 ? cyb.j7 : cyb.J5, this.Q1), false);
        io ioVar = this.P1;
        ioVar.u(a);
        int M = bm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        ioVar.setBounds(M - bm.M(48.0f), height - Math.min(bm.M(44.0f), getHeight()), M, height);
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        io ioVar = this.P1;
        if (ioVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        ioVar.a();
        int i4 = this.N1;
        ioVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
