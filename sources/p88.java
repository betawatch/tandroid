// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p88 extends FrameLayout {
    public final Paint a;
    public float b;
    public ata c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p88(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        ata ataVar = this.c;
        if (ataVar != null) {
            ataVar.d();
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
        ata ataVar2 = new ata(new dn4(f2 * 100.0f));
        bta btaVar = new bta(f * 100.0f);
        btaVar.b(z ? 500.0f : 650.0f);
        btaVar.a(1.0f);
        ataVar2.m = btaVar;
        this.c = ataVar2;
        ataVar2.b(new e30(this, (byte) 10));
        this.c.a(new nx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = ave.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(ave.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(rf6.a0 ? getWidth() - pm.M(28.0f) : pm.M(28.0f), -pm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
