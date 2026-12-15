// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ob8 extends FrameLayout {
    public final Paint a;
    public float b;
    public nza c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        nza nzaVar = this.c;
        if (nzaVar != null) {
            nzaVar.d();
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
        nza nzaVar2 = new nza(new vo4(f2 * 100.0f));
        oza ozaVar = new oza(f * 100.0f);
        ozaVar.b(z ? 500.0f : 650.0f);
        ozaVar.a(1.0f);
        nzaVar2.m = ozaVar;
        this.c = nzaVar2;
        nzaVar2.b(new p20(this, (byte) 10));
        this.c.a(new qx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = eyb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(eyb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(ii6.a0 ? getWidth() - bm.M(28.0f) : bm.M(28.0f), -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
