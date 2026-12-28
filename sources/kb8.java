// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public xxa c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            xxaVar.d();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            this.b = f;
            TextView textView = this.d.Y;
            if (textView != null) {
                textView.setAlpha((f * 0.2f) + 0.8f);
            }
            invalidate();
            return;
        }
        float f2 = this.b;
        if (f2 == f) {
            return;
        }
        xxa xxaVar2 = new xxa(new op4(f2 * 100.0f));
        yxa yxaVar = new yxa(f * 100.0f);
        yxaVar.b(z ? 500.0f : 650.0f);
        yxaVar.a(1.0f);
        xxaVar2.m = yxaVar;
        this.c = xxaVar2;
        xxaVar2.b(new j30(this, (byte) 10));
        this.c.a(new yx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = aje.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(aje.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(ki6.a0 ? getWidth() - nm.M(28.0f) : nm.M(28.0f), -nm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
