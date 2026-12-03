// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class cwc extends EditTextBoldCursor {
    public int N1;
    public final tl O1;
    public final un P1;
    public final /* synthetic */ stb Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwc(Context context, stb stbVar) {
        super(context);
        this.Q1 = stbVar;
        this.N1 = 960;
        this.O1 = new tl(this);
        un unVar = new un(false, true, true);
        this.P1 = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        unVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.O1.a(wtb.v0(this.N1 <= 0 ? wtb.p7 : wtb.P5, this.Q1), false);
        un unVar = this.P1;
        unVar.u(a);
        int M = pl.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        unVar.setBounds(M - pl.M(48.0f), height - Math.min(pl.M(44.0f), getHeight()), M, height);
        unVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        un unVar = this.P1;
        if (unVar == null) {
            return;
        }
        this.N1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        unVar.a();
        int i4 = this.N1;
        unVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P1 || super.verifyDrawable(drawable);
    }
}
