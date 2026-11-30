// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d68 extends FrameLayout {
    public final Paint a;
    public float b;
    public pta c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d68(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        pta ptaVar = this.c;
        if (ptaVar != null) {
            ptaVar.d();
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
        pta ptaVar2 = new pta(new yl4(f2 * 100.0f));
        qta qtaVar = new qta(f * 100.0f);
        qtaVar.b(z ? 500.0f : 650.0f);
        qtaVar.a(1.0f);
        ptaVar2.m = qtaVar;
        this.c = ptaVar2;
        ptaVar2.b(new h10(this, (byte) 11));
        this.c.a(new iw0(this, (byte) 6));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = xrb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(xrb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(xd6.a0 ? getWidth() - hl.M(28.0f) : hl.M(28.0f), -hl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
