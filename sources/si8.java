// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class si8 extends FrameLayout {
    public final Paint a;
    public float b;
    public h8b c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si8(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        h8b h8bVar = this.c;
        if (h8bVar != null) {
            h8bVar.d();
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
        h8b h8bVar2 = new h8b(new rt4(f2 * 100.0f));
        i8b i8bVar = new i8b(f * 100.0f);
        i8bVar.b(z ? 500.0f : 650.0f);
        i8bVar.a(1.0f);
        h8bVar2.m = i8bVar;
        this.c = h8bVar2;
        h8bVar2.b(new a40(this, (byte) 10));
        this.c.a(new cz0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = d7c.I6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(d7c.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(uo6.a0 ? getWidth() - cn.M(28.0f) : cn.M(28.0f), -cn.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
