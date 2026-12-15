// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public pza c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        pza pzaVar = this.c;
        if (pzaVar != null) {
            pzaVar.d();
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
        pza pzaVar2 = new pza(new vo4(f2 * 100.0f));
        qza qzaVar = new qza(f * 100.0f);
        qzaVar.b(z ? 500.0f : 650.0f);
        qzaVar.a(1.0f);
        pzaVar2.m = qzaVar;
        this.c = pzaVar2;
        pzaVar2.b(new p20(this, (byte) 10));
        this.c.a(new qx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = gyb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(gyb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(ki6.a0 ? getWidth() - bm.M(28.0f) : bm.M(28.0f), -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
