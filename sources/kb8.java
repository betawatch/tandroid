// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kb8 extends FrameLayout {
    public final Paint a;
    public float b;
    public jza c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        jza jzaVar = this.c;
        if (jzaVar != null) {
            jzaVar.d();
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
        jza jzaVar2 = new jza(new so4(f2 * 100.0f));
        kza kzaVar = new kza(f * 100.0f);
        kzaVar.b(z ? 500.0f : 650.0f);
        kzaVar.a(1.0f);
        jzaVar2.m = kzaVar;
        this.c = jzaVar2;
        jzaVar2.b(new p20(this, (byte) 10));
        this.c.a(new qx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = vxb.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(vxb.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(fi6.a0 ? getWidth() - bm.M(28.0f) : bm.M(28.0f), -bm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
