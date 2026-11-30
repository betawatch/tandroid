// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v48 extends FrameLayout {
    public final Paint a;
    public float b;
    public hsa c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v48(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        hsa hsaVar = this.c;
        if (hsaVar != null) {
            hsaVar.d();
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
        hsa hsaVar2 = new hsa(new tl4(f2 * 100.0f));
        isa isaVar = new isa(f * 100.0f);
        isaVar.b(z ? 500.0f : 650.0f);
        isaVar.a(1.0f);
        hsaVar2.m = isaVar;
        this.c = hsaVar2;
        hsaVar2.b(new h10(this, (byte) 11));
        this.c.a(new iw0(this, (byte) 6));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = pqb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(pqb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(sc6.a0 ? getWidth() - gl.M(28.0f) : gl.M(28.0f), -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
