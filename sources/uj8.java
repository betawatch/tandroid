// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uj8 extends FrameLayout {
    public final Paint a;
    public float b;
    public g9b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        g9b g9bVar = this.c;
        if (g9bVar != null) {
            g9bVar.d();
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
        g9b g9bVar2 = new g9b(new tt4(f2 * 100.0f));
        h9b h9bVar = new h9b(f * 100.0f);
        h9bVar.b(z ? 500.0f : 650.0f);
        h9bVar.a(1.0f);
        g9bVar2.m = h9bVar;
        this.c = g9bVar2;
        g9bVar2.b(new a40(this, (byte) 10));
        this.c.a(new dz0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = l8c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(l8c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(xo6.a0 ? getWidth() - cn.M(28.0f) : cn.M(28.0f), -cn.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
