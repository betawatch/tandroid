// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ed8 extends FrameLayout {
    public final Paint a;
    public float b;
    public sza c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed8(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        sza szaVar = this.c;
        if (szaVar != null) {
            szaVar.d();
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
        sza szaVar2 = new sza(new pp4(f2 * 100.0f));
        tza tzaVar = new tza(f * 100.0f);
        tzaVar.b(z ? 500.0f : 650.0f);
        tzaVar.a(1.0f);
        szaVar2.m = tzaVar;
        this.c = szaVar2;
        szaVar2.b(new j30(this, (byte) 10));
        this.c.a(new yx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = yle.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(yle.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(fj6.a0 ? getWidth() - nm.M(28.0f) : nm.M(28.0f), -nm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
