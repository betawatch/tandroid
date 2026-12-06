// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ayc extends EditTextBoldCursor {
    public int N1;
    public final yl O1;
    public final zn P1;
    public final /* synthetic */ nvb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayc(Context context, nvb nvbVar) {
        super(context);
        this.Q1 = nvbVar;
        this.N1 = 960;
        this.O1 = new yl(this);
        zn znVar = new zn(false, true, true);
        this.P1 = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        znVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(svb.w0(this.N1 <= 0 ? svb.p7 : svb.P5, this.Q1), false);
        zn znVar = this.P1;
        znVar.u(a);
        int M = ul.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        znVar.setBounds(M - ul.M(48.0f), height - Math.min(ul.M(44.0f), getHeight()), M, height);
        znVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zn znVar = this.P1;
        if (znVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        znVar.a();
        int i4 = this.N1;
        znVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
