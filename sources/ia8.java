// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ia8 extends FrameLayout {
    public final Paint a;
    public float b;
    public zxa c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        zxa zxaVar = this.c;
        if (zxaVar != null) {
            zxaVar.d();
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
        zxa zxaVar2 = new zxa(new eo4(f2 * 100.0f));
        aya ayaVar = new aya(f * 100.0f);
        ayaVar.b(z ? 500.0f : 650.0f);
        ayaVar.a(1.0f);
        zxaVar2.m = ayaVar;
        this.c = zxaVar2;
        zxaVar2.b(new p20(this, (byte) 10));
        this.c.a(new qx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = jwb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(jwb.Ti);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(jh6.a0 ? getWidth() - am.M(28.0f) : am.M(28.0f), -am.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
