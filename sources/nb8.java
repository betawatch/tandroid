// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public mza c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        mza mzaVar = this.c;
        if (mzaVar != null) {
            mzaVar.d();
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
        mza mzaVar2 = new mza(new uo4(f2 * 100.0f));
        nza nzaVar = new nza(f * 100.0f);
        nzaVar.b(z ? 500.0f : 650.0f);
        nzaVar.a(1.0f);
        mzaVar2.m = nzaVar;
        this.c = mzaVar2;
        mzaVar2.b(new p20(this, (byte) 10));
        this.c.a(new qx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = cyb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(cyb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(hi6.a0 ? getWidth() - bm.M(28.0f) : bm.M(28.0f), -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
