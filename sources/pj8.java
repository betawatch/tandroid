// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pj8 extends FrameLayout {
    public final Paint a;
    public float b;
    public z8b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        z8b z8bVar = this.c;
        if (z8bVar != null) {
            z8bVar.d();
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
        z8b z8bVar2 = new z8b(new mt4(f2 * 100.0f));
        a9b a9bVar = new a9b(f * 100.0f);
        a9bVar.b(z ? 500.0f : 650.0f);
        a9bVar.a(1.0f);
        z8bVar2.m = a9bVar;
        this.c = z8bVar2;
        z8bVar2.b(new y30(this, (byte) 10));
        this.c.a(new yy0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = ord.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(ord.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(qo6.a0 ? getWidth() - an.M(28.0f) : an.M(28.0f), -an.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
