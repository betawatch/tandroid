// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f58 extends FrameLayout {
    public final Paint a;
    public float b;
    public qsa c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f58(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        qsa qsaVar = this.c;
        if (qsaVar != null) {
            qsaVar.d();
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
        qsa qsaVar2 = new qsa(new bm4(f2 * 100.0f));
        rsa rsaVar = new rsa(f * 100.0f);
        rsaVar.b(z ? 500.0f : 650.0f);
        rsaVar.a(1.0f);
        qsaVar2.m = rsaVar;
        this.c = qsaVar2;
        qsaVar2.b(new h20(this, (byte) 11));
        this.c.a(new hx0(this, (byte) 6));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = brb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(brb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(nd6.a0 ? getWidth() - hm.L(28.0f) : hm.L(28.0f), -hm.L(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
