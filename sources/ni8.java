// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ni8 extends FrameLayout {
    public final Paint a;
    public float b;
    public a8b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        a8b a8bVar = this.c;
        if (a8bVar != null) {
            a8bVar.d();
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
        a8b a8bVar2 = new a8b(new lt4(f2 * 100.0f));
        b8b b8bVar = new b8b(f * 100.0f);
        b8bVar.b(z ? 500.0f : 650.0f);
        b8bVar.a(1.0f);
        a8bVar2.m = b8bVar;
        this.c = a8bVar2;
        a8bVar2.b(new y30(this, (byte) 10));
        this.c.a(new yy0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = fqd.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(fqd.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(oo6.a0 ? getWidth() - an.M(28.0f) : an.M(28.0f), -an.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
