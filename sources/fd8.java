// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fd8 extends FrameLayout {
    public final Paint a;
    public float b;
    public l1b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        l1b l1bVar = this.c;
        if (l1bVar != null) {
            l1bVar.d();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            this.b = f;
            TextView textView = this.d.V;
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
        l1b l1bVar2 = new l1b(new to4(f2 * 100.0f));
        m1b m1bVar = new m1b(f * 100.0f);
        m1bVar.b(z ? 500.0f : 650.0f);
        m1bVar.a(1.0f);
        l1bVar2.m = m1bVar;
        this.c = l1bVar2;
        l1bVar2.b(new p20(this, (byte) 10));
        this.c.a(new mx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = p0c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(p0c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(wi6.a0 ? getWidth() - bm.M(28.0f) : bm.M(28.0f), -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
