// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kyc extends EditTextBoldCursor {
    public int N1;
    public final em O1;
    public final ho P1;
    public final /* synthetic */ ewb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyc(Context context, ewb ewbVar) {
        super(context);
        this.Q1 = ewbVar;
        this.N1 = 960;
        this.O1 = new em(this);
        ho hoVar = new ho(false, true, true);
        this.P1 = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        hoVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(jwb.w0(this.N1 <= 0 ? jwb.p7 : jwb.P5, this.Q1), false);
        ho hoVar = this.P1;
        hoVar.u(a);
        int M = am.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        hoVar.setBounds(M - am.M(48.0f), height - Math.min(am.M(44.0f), getHeight()), M, height);
        hoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ho hoVar = this.P1;
        if (hoVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        hoVar.a();
        int i4 = this.N1;
        hoVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
