// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m98 extends FrameLayout {
    public final Paint a;
    public float b;
    public jxa c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m98(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        jxa jxaVar = this.c;
        if (jxaVar != null) {
            jxaVar.d();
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
        jxa jxaVar2 = new jxa(new ao4(f2 * 100.0f));
        kxa kxaVar = new kxa(f * 100.0f);
        kxaVar.b(z ? 500.0f : 650.0f);
        kxaVar.a(1.0f);
        jxaVar2.m = kxaVar;
        this.c = jxaVar2;
        jxaVar2.b(new l20(this, (byte) 10));
        this.c.a(new lx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = svb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(svb.Ti);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(fg6.a0 ? getWidth() - ul.M(28.0f) : ul.M(28.0f), -ul.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
