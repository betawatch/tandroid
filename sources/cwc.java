// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class cwc extends EditTextBoldCursor {
    public int N1;
    public final sl O1;
    public final tn P1;
    public final /* synthetic */ stb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwc(Context context, stb stbVar) {
        super(context);
        this.Q1 = stbVar;
        this.N1 = 960;
        this.O1 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.P1 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        tnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(xtb.v0(this.N1 <= 0 ? xtb.p7 : xtb.P5, this.Q1), false);
        tn tnVar = this.P1;
        tnVar.u(a);
        int M = ol.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        tnVar.setBounds(M - ol.M(48.0f), height - Math.min(ol.M(44.0f), getHeight()), M, height);
        tnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.P1;
        if (tnVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        tnVar.a();
        int i4 = this.N1;
        tnVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
