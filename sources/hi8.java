// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hi8 extends FrameLayout {
    public final Paint a;
    public float b;
    public j7b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        j7b j7bVar = this.c;
        if (j7bVar != null) {
            j7bVar.d();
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
        j7b j7bVar2 = new j7b(new ns4(f2 * 100.0f));
        k7b k7bVar = new k7b(f * 100.0f);
        k7bVar.b(z ? 500.0f : 650.0f);
        k7bVar.a(1.0f);
        j7bVar2.m = k7bVar;
        this.c = j7bVar2;
        j7bVar2.b(new z20(this, (byte) 10));
        this.c.a(new ey0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = j6c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(j6c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(on6.a0 ? getWidth() - cm.M(28.0f) : cm.M(28.0f), -cm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
